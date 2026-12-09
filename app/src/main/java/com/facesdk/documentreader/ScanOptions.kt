package com.facesdk.documentreader

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/**
 * Public keep-list FaceSDK scan options for the demo UI.
 * Pipeline is always full KYC + authenticity in the SDK; omitted keys use full defaults.
 */
object ScanOptions {
    private const val PREFS = "fp_scan_options"

    data class State(
        var lang: String = "",
        var checks: Set<String> = setOf("sharp", "glare", "cover"),
        var checksStrict: Boolean = false,
        var verifyStrict: Boolean = false,
        var cropped: Boolean = false,
        var mergeNames: Boolean = true,
        var qaMinDpi: Int = 150,
        var qaMaxTilt: Int = 10,
        var qaMargin: Int = 0,
    )

    fun load(context: Context): State {
        val p = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        fun csv(key: String, def: String) =
            p.getString(key, def)?.split(',')?.map { it.trim() }?.filter { it.isNotEmpty() }?.toSet()
                ?: emptySet()
        // Prefer mergeNames; migrate from legacy longestNames pref if present.
        val mergeNames = when {
            p.contains("mergeNames") -> p.getBoolean("mergeNames", true)
            p.contains("longestNames") -> p.getBoolean("longestNames", true)
            else -> true
        }
        return State(
            lang = p.getString("lang", "") ?: "",
            checks = csv("checks", "sharp,glare,cover").intersect(setOf("sharp", "glare", "cover")),
            checksStrict = p.getBoolean("checksStrict", false),
            verifyStrict = p.getBoolean("verifyStrict", false),
            cropped = p.getBoolean("cropped", false),
            mergeNames = mergeNames,
            qaMinDpi = if (p.contains("qaMinDpi")) p.getInt("qaMinDpi", 150) else 150,
            qaMaxTilt = if (p.contains("qaMaxTilt")) p.getInt("qaMaxTilt", 10) else 10,
            qaMargin = if (p.contains("qaMargin")) p.getInt("qaMargin", 0) else 0,
        )
    }

    fun save(context: Context, s: State) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putString("lang", s.lang)
            .putString("checks", s.checks.joinToString(","))
            .putBoolean("checksStrict", s.checksStrict)
            .putBoolean("verifyStrict", s.verifyStrict)
            .putBoolean("cropped", s.cropped)
            .putBoolean("mergeNames", s.mergeNames)
            .putInt("qaMinDpi", s.qaMinDpi)
            .putInt("qaMaxTilt", s.qaMaxTilt)
            .putInt("qaMargin", s.qaMargin)
            .remove("longestNames")
            .remove("requireText")
            .remove("maskGuide")
            .apply()
    }

    fun toJson(s: State): JSONObject {
        val o = JSONObject()
        val langs = s.lang.split(',').map { it.trim() }.filter { it.isNotEmpty() }
        if (langs.isNotEmpty()) o.put("lang", JSONArray(langs))
        o.put("checks", JSONArray(s.checks.toList()))
        if (s.checksStrict) o.put("checksStrict", true)
        if (s.verifyStrict) o.put("verifyStrict", true)
        if (s.cropped) o.put("photo", JSONObject().put("cropped", true))
        val fine = JSONObject()
        fine.put("mergeNames", s.mergeNames)
        fine.put(
            "qa",
            JSONObject()
                .put("minDpi", s.qaMinDpi)
                .put("maxTilt", s.qaMaxTilt)
                .put("margin", s.qaMargin),
        )
        o.put("fine", fine)
        return o
    }
}
