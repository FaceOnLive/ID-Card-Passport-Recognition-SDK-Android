package com.facesdk.documentreader

import android.content.Context
import android.graphics.Bitmap
import android.util.Base64
import com.facesdk.documentreadersdk.DocumentReaderSDK
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream

/**
 * Session helper for still OCR / MRZ / barcode.
 *
 * Camera calls [startGallery] immediately before [DocumentReaderSDK.recognize].
 * Gallery uses [recognize] (front + optional back in one ProcessImage).
 */
object DocSdkSession {
    fun startGallery() = DocumentReaderSDK.startNewSession(
        "{}"
    )

    /**
     * Recognize with demo capability options (modern FaceSDK JSON).
     * Falls back to legacy [DocumentReaderSDK.recognize] if documentProcess is unavailable.
     * @return Pair(json, optional user-facing deny message shown before/after the call)
     */
    fun recognize(context: Context, front: Bitmap, back: Bitmap? = null): Pair<String, String?> {
        val status = LicenseStatus.current()
        val wantAuth = true
        val deny = status.denyMessage(wantRecognition = true, wantAuthenticity = wantAuth)
        return try {
            val state = ScanOptions.load(context)
            val options = ScanOptions.toJson(state)
            recognizeWithModernOptions(front, back, options) to deny
        } catch (e: Exception) {
            "{\"msg\":\"${e.message}\"}" to deny
        }
    }

    private fun jpegBase64(bmp: Bitmap): String {
        val baos = ByteArrayOutputStream()
        bmp.compress(Bitmap.CompressFormat.JPEG, 90, baos)
        return Base64.encodeToString(baos.toByteArray(), Base64.NO_WRAP)
    }

    private fun recognizeWithModernOptions(front: Bitmap, back: Bitmap?, options: JSONObject): String {
        val images = JSONArray()
            .put(JSONObject().put("image", jpegBase64(front)).put("page_idx", 0))
        if (back != null) {
            images.put(JSONObject().put("image", jpegBase64(back)).put("page_idx", 1))
            options.put("multipageProcessing", true)
        }
        return DocumentReaderSDK.documentProcess(images.toString(), "", options.toString())
    }
}
