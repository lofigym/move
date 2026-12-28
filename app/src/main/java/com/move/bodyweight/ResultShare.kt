package com.move.bodyweight

import android.app.Activity
import android.content.Intent
import android.webkit.JavascriptInterface

/** Opens the system share sheet with a text. The page calls it as window.MoveShare. */
class ResultShare(private val activity: Activity) {
    @JavascriptInterface
    fun share(text: String) {
        activity.runOnUiThread(object : Runnable {
            override fun run() {
                val send = Intent(Intent.ACTION_SEND)
                    .setType("text/plain")
                    .putExtra(Intent.EXTRA_TEXT, text)
                try {
                    activity.startActivity(Intent.createChooser(send, null))
                } catch (e: Exception) {
                    // No app can receive the text: stay on the result screen.
                }
            }
        })
    }
}
