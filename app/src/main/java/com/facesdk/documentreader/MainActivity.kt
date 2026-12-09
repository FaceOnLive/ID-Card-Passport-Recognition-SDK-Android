package com.facesdk.documentreader

import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.facesdk.documentreadersdk.DocumentReaderSDK

/**
 * Sample host for [com.facesdk.documentreadersdk.DocumentReaderSDK].
 *
 * Init (background thread): [DocumentReaderSDK.getMachineCode] → [DocumentReaderSDK.setActivation] → [DocumentReaderSDK.init].
 * Replace [LICENSE_KEY] with an `FP1.…` key issued for **your** `applicationId`.
 *
 * Home tiles: Camera | Gallery | About
 */
class MainActivity : AppCompatActivity() {

    companion object {
        /** `FP1.…` from FaceSDK for this app's `applicationId`. */
        private const val LICENSE_KEY =
            "RlBMMQMAAQCKqQKT3dYZdplTtoQbAgAA2Y3esi3G9r8a+qAHq8RL3vOOyn9JUB2z1k3gEhy87ivO3zLLH6kWUtg0anIiYGL4ROdZRJ3DyjRMHhocqyVV9fOadvjaieRq9jsHhGwOivWceJ49K7oDvMqCK/E2nkML6JVeo4f9r1Uw9PggAuOeuzGf2d1aq/0HcuSq5i6KJJky9pazaQj3Pon9IDD+ch2mJXMDVWoML+lXiJAZ8j0kt1fw4UPD76h7+vWhtx6bZausYtPFVgk8PlahNq9p8zqDevmgdAm/yZxK+eAIY096G2opBstFMQp5111y9pbqUIcxpwK/O02ZdC/7DI7jfC+PTbzkMP7CzJog8zFSZQMve/On7VhPNwe9JodMSL/T5/BmyIwdlbwgTk55TF43hIyqj60Je+uHYKyptlNCnR0jejjmkkxBHrTryYUtiT96U2hI5na4s30YDQDruhwdOFeIDBuog3YFMH1BgaoWkInxKao3cqX5/m8fZukNIEF34sO9nWJIDG34VVNLoKnVwP+wAofPDc2jR6dmaorom/z9xQFnYHpZWRTeslkhsZ0TebjpDecjdoBHSIEgDWQ6FcrqcQ4d8Y+2NOplYwOM1J105U3aJGgJcyvrX/wx4eS6F1KXmIk7t1JqGV/Fe7wz7SObXO/BbJOs85QkeQ63AR+XGfbAbwieI8aWO4kF4p3f4/31oUjve92hhrlxebSS7vjNpU9Zn//VYGUGOemKADCBhwJCAdZCqbv/gWgZo0a0qNqN6lUe6t9NheBZGx1h2x6Id6QN2heS7PbbCoT5OJYA10j6Ru68VB3oaf1JmaKiLqnjBeCBAkF0beOgWLypspOUhm8iFv6v+pYUZyL0+ptZdIYhXG45qaMVj4EiDqHA2S92wfO1NgNDhjrz1O68/dj0PMujgnlNaw=="
    }

    private lateinit var txtStatusNotification: TextView
    private var loadingDialog: AlertDialog? = null
    private var sdkReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        txtStatusNotification = findViewById(R.id.txtStatusNotification)

        findViewById<ImageView>(R.id.imgHomeLogo).setOnClickListener {
            startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.company_website_url)))
            )
        }

        findViewById<View>(R.id.cardCamera).setOnClickListener {
            if (!ensureReady()) return@setOnClickListener
            startActivity(Intent(this, CameraActivity::class.java))
        }
        findViewById<View>(R.id.cardGallery).setOnClickListener {
            if (!ensureReady()) return@setOnClickListener
            startActivity(Intent(this, GalleryActivity::class.java))
        }
        findViewById<View>(R.id.cardAbout).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
        findViewById<View>(R.id.cardAbout).setOnLongClickListener {
            showCapabilitiesDialog()
            true
        }
        findViewById<TextView>(R.id.txtTitle).setOnLongClickListener {
            showCapabilitiesDialog()
            true
        }

        updateStatus(getString(R.string.sdk_loading), R.color.status_info)

        Thread {
            try {
                // License is bound to applicationId. Init loads the engine — keep off the UI thread.
                val machine = DocumentReaderSDK.getMachineCode(this) ?: ""
                val act = DocumentReaderSDK.setActivation(this, LICENSE_KEY)
                val init = if (act == DocumentReaderSDK.SDK_SUCCESS) DocumentReaderSDK.init(this) else act
                sdkReady = init == DocumentReaderSDK.SDK_SUCCESS
                android.util.Log.i("DocumentReaderSDKDemo", "machine=$machine init=$init ready=$sdkReady")
                runOnUiThread {
                    if (sdkReady) {
                        val label = try {
                            LicenseStatus.current().label
                        } catch (_: Throwable) {
                            ""
                        }
                        if (label.isNotBlank()) {
                            updateStatus(
                                getString(R.string.sdk_ready_with_license, label),
                                R.color.status_ok,
                            )
                        } else {
                            updateStatus(getString(R.string.sdk_ready), R.color.status_ok)
                        }
                    } else {
                        val msg = when (init) {
                            1 -> getString(R.string.sdk_license_invalid)
                            2 -> getString(R.string.sdk_license_expired)
                            3 -> getString(R.string.sdk_not_activated)
                            4 -> getString(R.string.sdk_init_failed)
                            5 -> getString(R.string.sdk_no_database)
                            6 -> getString(R.string.sdk_database_load_error)
                            else -> getString(R.string.sdk_failed) + ": " + init
                        }
                        updateStatus(msg, R.color.status_error)
                    }
                    maybeSelfTest()
                }
            } catch (t: Throwable) {
                android.util.Log.e("DocumentReaderSDKDemo", "init", t)
                runOnUiThread {
                    updateStatus(getString(R.string.sdk_failed) + ": " + (t.message ?: "Init failed"), R.color.status_error)
                }
            }
        }.start()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        maybeSelfTest()
    }

    private fun updateStatus(message: String, colorResId: Int) {
        txtStatusNotification.text = message
        val color = ContextCompat.getColor(this, colorResId)
        txtStatusNotification.background?.setTint(color)
    }

    private fun ensureReady(): Boolean {
        if (sdkReady) return true
        Toast.makeText(this, R.string.sdk_failed, Toast.LENGTH_SHORT).show()
        return false
    }

    /** Long-press title or About to tune the public keep-list options. */
    private fun showCapabilitiesDialog() {
        val state = ScanOptions.load(this)
        val checkLabels = arrayOf("sharp", "glare", "cover")
        val checkChecked = BooleanArray(checkLabels.size) { checkLabels[it] in state.checks }
        val flagLabels = arrayOf(
            "checksStrict", "verifyStrict", "photo.cropped", "Merge names across sources",
        )
        val flagChecked = booleanArrayOf(
            state.checksStrict, state.verifyStrict, state.cropped, state.mergeNames,
        )

        AlertDialog.Builder(this)
            .setTitle("Scan settings")
            .setMultiChoiceItems(checkLabels, checkChecked) { _, which, isChecked ->
                checkChecked[which] = isChecked
            }
            .setPositiveButton("Flags…") { _, _ ->
                state.checks = checkLabels.filterIndexed { i, _ -> checkChecked[i] }.toSet()
                AlertDialog.Builder(this)
                    .setTitle("Strict / cropped / names")
                    .setMultiChoiceItems(flagLabels, flagChecked) { _, which, isChecked ->
                        flagChecked[which] = isChecked
                    }
                    .setPositiveButton("Save") { _, _ ->
                        state.checksStrict = flagChecked[0]
                        state.verifyStrict = flagChecked[1]
                        state.cropped = flagChecked[2]
                        state.mergeNames = flagChecked[3]
                        ScanOptions.save(this, state)
                        Toast.makeText(
                            this,
                            "Saved checks=${state.checks.size} strict=${state.checksStrict}/${state.verifyStrict}",
                            Toast.LENGTH_SHORT,
                        ).show()
                    }
                    .setNegativeButton(android.R.string.cancel, null)
                    .show()
            }
            .setNeutralButton("Reset") { _, _ ->
                ScanOptions.save(this, ScanOptions.State())
                Toast.makeText(this, "Settings reset", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    /** Hidden: adb … --es process_path /sdcard/id.jpg
     *  Two-page: --es process_front … --es process_back …
     *  Locate only: --es locate_path /sdcard/id.jpg */
    private fun maybeSelfTest() {
        if (!sdkReady) return
        val quiet = intent?.getStringExtra("selftest_quiet") == "1"
        val locatePath = intent?.getStringExtra("locate_path")
        if (locatePath != null) {
            intent?.removeExtra("locate_path")
            val bmp = BitmapFactory.decodeFile(locatePath)
            if (bmp == null) {
                android.util.Log.e("DocumentReaderSDKDemo", "locate could not decode $locatePath")
                return
            }
            Thread {
                val json = try {
                    DocumentReaderSDK.locateDocument(bmp)
                } catch (t: Throwable) {
                    "{\"msg\":\"${t.message}\"}"
                }
                val pct = ResultParser.documentPercent(json)
                val side = ResultParser.documentSide(json)
                val name = try {
                    org.json.JSONObject(json.trim()).optString("documentName", "")
                } catch (_: Exception) {
                    ""
                }
                val corners = ResultParser.documentCorners(json) != null
                android.util.Log.i(
                    "DocumentReaderSDKDemo",
                    "locate path=$locatePath score=$pct side=$side name=$name corners=$corners head=${json.take(280)}"
                )
            }.start()
            return
        }
        val frontPath = intent?.getStringExtra("process_front")
            ?: intent?.getStringExtra("process_path")
            ?: return
        val backPath = intent?.getStringExtra("process_back")
        intent?.removeExtra("process_path")
        intent?.removeExtra("process_front")
        intent?.removeExtra("process_back")
        val front = BitmapFactory.decodeFile(frontPath)
        if (front == null) {
            android.util.Log.e("DocumentReaderSDKDemo", "self-test could not decode $frontPath")
            return
        }
        val back = backPath?.let { BitmapFactory.decodeFile(it) }
        if (!quiet) showDialog("Processing image")
        Thread {
            val (ocr, deny) = try {
                DocSdkSession.recognize(this, front, back)
            } catch (t: Throwable) {
                "{\"msg\":\"${t.message}\"}" to null
            }
            val name = try {
                org.json.JSONObject(ocr.trim()).optString("documentName", "")
            } catch (_: Exception) {
                ""
            }
            android.util.Log.i(
                "DocumentReaderSDKDemo",
                "recognize path=$frontPath back=${backPath ?: "-"} len=${ocr.length} " +
                    "ocr=${ocr.contains("\"ocr\"")} mrz=${ocr.contains("\"mrz\"")} " +
                    "barcode=${ocr.contains("\"barcode\"")} name=$name deny=${deny ?: "-"} head=${ocr.take(240)}"
            )
            runOnUiThread {
                if (!quiet) {
                    dismissDialog()
                    if (!deny.isNullOrBlank()) {
                        Toast.makeText(this, deny, Toast.LENGTH_LONG).show()
                    }
                    ResultActivity.open(this, ocr)
                }
            }
        }.start()
    }

    private fun showDialog(msg: String) {
        if (loadingDialog?.isShowing == true) return
        loadingDialog = AlertDialog.Builder(this)
            .setMessage(msg)
            .setCancelable(false)
            .show()
    }

    private fun dismissDialog() {
        loadingDialog?.dismiss()
        loadingDialog = null
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isFinishing) {
            try {
                // Unload native engine when this activity is actually finishing.
                DocumentReaderSDK.deinit()
            } catch (_: Throwable) {
            }
        }
    }
}
