package com.move.bodyweight

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.media.AudioManager
import android.net.Uri
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.view.WindowManager

class MainActivity : Activity() {
    private lateinit var webView: WebView
    private lateinit var signalFocus: SignalFocus

    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        window.statusBarColor = Color.parseColor("#101a17")
        window.navigationBarColor = Color.parseColor("#14201b")

        // Volume buttons always change the media volume, which the signals use.
        volumeControlStream = AudioManager.STREAM_MUSIC

        signalFocus = SignalFocus(applicationContext)
        webView = WebView(this)
        webView.setBackgroundColor(Color.parseColor("#101a17"))
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = true
        webView.settings.allowContentAccess = false
        webView.settings.javaScriptCanOpenWindowsAutomatically = false
        webView.settings.setSupportMultipleWindows(false)
        // Only the bundled page is ever loaded here; web links open in the browser.
        webView.addJavascriptInterface(signalFocus, "MoveSound")
        webView.addJavascriptInterface(ResultShare(this), "MoveShare")
        webView.webViewClient = ExternalLinks()
        webView.webChromeClient = WebChromeClient()
        setContentView(webView)

        if (savedInstanceState == null) {
            webView.loadUrl("file:///android_asset/index.html")
        } else {
            webView.restoreState(savedInstanceState)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        webView.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    override fun onStop() {
        signalFocus.release()
        super.onStop()
    }

    @Deprecated("Deprecated in Android API")
    override fun onBackPressed() {
        if (this::webView.isInitialized && webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    // Web links (such as the support page) open in the phone's browser.
    private inner class ExternalLinks : WebViewClient() {
        @Suppress("OverridingDeprecatedMember", "DEPRECATION")
        override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
            if (!url.startsWith("https://")) return false
            try {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
            } catch (e: Exception) {
                // No browser installed: stay in the app.
            }
            return true
        }
    }
}
