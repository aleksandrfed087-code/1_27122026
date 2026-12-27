package ru.svetlogorsk.transit

import android.app.Activity
import android.os.Bundle
import android.view.WindowManager
import android.webkit.WebView

class PreviewActivity : Activity() {
    private var webView: WebView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        val view = WebFactory.create(this)
        webView = view
        setContentView(view)
    }

    override fun onDestroy() {
        webView?.destroy()
        webView = null
        super.onDestroy()
    }
}
