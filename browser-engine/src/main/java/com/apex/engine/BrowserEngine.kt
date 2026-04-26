package com.apex.engine

import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * BrowserEngine - Core WebView wrapper with ad-blocking and privacy features
 */
class BrowserEngine(
    private val context: Context,
    private val adBlocker: AdBlocker = AdBlocker()
) {
    private val _engineState = MutableStateFlow(EngineState())
    val engineState: StateFlow<EngineState> = _engineState
    
    private var webView: WebView? = null
    
    fun createWebView(): WebView {
        return WebView(context).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.loadWithOverviewMode = true
            settings.useWideViewPort = true
            settings.builtInZoomControls = true
            settings.displayZoomControls = false
            settings.cacheMode = android.webkit.WebSettings.LOAD_DEFAULT
            
            // Enable dark mode support
            settings.forceDark = android.webkit.WebSettings.FORCE_DARK_ON
            
            webViewClient = ApexWebViewClient(adBlocker)
            
            webChromeClient = object : android.webkit.WebChromeClient() {
                override fun onProgressChanged(view: WebView?, newProgress: Int) {
                    _engineState.value = _engineState.value.copy(
                        loadingProgress = newProgress,
                        isLoading = newProgress < 100
                    )
                }
                
                override fun onReceivedTitle(view: WebView?, title: String?) {
                    _engineState.value = _engineState.value.copy(title = title ?: "")
                }
                
                override fun onReceivedIcon(view: WebView?, icon: android.graphics.Bitmap?) {
                    // Handle favicon
                }
            }
            
            webView = this
        }
    }
    
    fun loadUrl(url: String) {
        webView?.loadUrl(url)
        _engineState.value = _engineState.value.copy(
            currentUrl = url,
            isLoading = true
        )
    }
    
    fun goBack(): Boolean {
        return webView?.canGoBack() == true && webView?.goBack() != null
    }
    
    fun goForward(): Boolean {
        return webView?.canGoForward() == true && webView?.goForward() != null
    }
    
    fun reload() {
        webView?.reload()
    }
    
    fun stopLoading() {
        webView?.stopLoading()
    }
    
    fun canGoBack(): Boolean = webView?.canGoBack() == false
    fun canGoForward(): Boolean = webView?.canGoForward() == false
    
    fun getCurrentUrl(): String = webView?.url ?: ""
    fun getTitle(): String = webView?.title ?: ""
    
    fun enableReaderMode() {
        // TODO: Implement reader mode extraction
    }
    
    fun disableReaderMode() {
        // TODO: Implement reader mode exit
    }
    
    fun clearData() {
        webView?.clearHistory()
        webView?.clearCache(true)
        webView?.clearFormData()
    }
    
    fun destroy() {
        webView?.destroy()
        webView = null
    }
}

data class EngineState(
    val currentUrl: String = "",
    val title: String = "",
    val loadingProgress: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null,
    val canGoBack: Boolean = false,
    val canGoForward: Boolean = false,
    val isReaderModeAvailable: Boolean = false
)

/**
 * Custom WebViewClient with ad-blocking support
 */
class ApexWebViewClient(
    private val adBlocker: AdBlocker
) : WebViewClient() {
    
    override fun shouldInterceptRequest(
        view: WebView?,
        request: WebResourceRequest?
    ): WebResourceResponse? {
        val url = request?.url?.toString() ?: return null
        
        if (adBlocker.shouldBlock(url)) {
            return createEmptyResponse()
        }
        
        return super.shouldInterceptRequest(view, request)
    }
    
    override fun onPageFinished(view: WebView?, url: String?) {
        super.onPageFinished(view, url)
        // Inject reader mode script if available
    }
    
    private fun createEmptyResponse(): WebResourceResponse {
        return WebResourceResponse(
            "text/plain",
            "utf-8",
            java.io.ByteArrayInputStream("".toByteArray())
        )
    }
}
