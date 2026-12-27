package ru.svetlogorsk.transit

import android.service.dreams.DreamService
import android.webkit.WebView

class TransitDreamService : DreamService() {
    private var webView: WebView? = null

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        isInteractive = false
        isFullscreen = true
        isScreenBright = true
        val view = WebFactory.create(this)
        webView = view
        setContentView(view)
    }

    override fun onDetachedFromWindow() {
        webView?.destroy()
        webView = null
        super.onDetachedFromWindow()
    }
}
