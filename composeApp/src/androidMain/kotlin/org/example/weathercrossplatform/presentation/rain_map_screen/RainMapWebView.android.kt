package org.example.weathercrossplatform.presentation.rain_map_screen

import android.annotation.SuppressLint
import android.os.Build
import android.view.View
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView

@SuppressLint("SetJavaScriptEnabled")
@Composable
actual fun RainMapWebView(
    latitude: Double,
    longitude: Double,
    zoom: Int,
    date: String,
    hour: String,
    modifier: Modifier
) {
    val weatherApiBaseUrl = "https://weathermaps.weatherapi.com/"
    val context = LocalContext.current
    val webView = remember { WebView(context) }
    val html = remember(latitude, longitude, zoom, date, hour) {
        buildRainMapHtmlAndroid(
            latitude = latitude,
            longitude = longitude,
            zoom = zoom,
            date = date,
            hour = hour
        )
    }

    LaunchedEffect(html) {
        webView.setLayerType(View.LAYER_TYPE_HARDWARE, null)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.loadsImagesAutomatically = true
        webView.settings.useWideViewPort = true
        webView.settings.loadWithOverviewMode = true
        webView.settings.javaScriptCanOpenWindowsAutomatically = true
        webView.settings.mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        webView.settings.mediaPlaybackRequiresUserGesture = false
        webView.settings.cacheMode = WebSettings.LOAD_DEFAULT
        webView.settings.setSupportZoom(false)
        webView.settings.displayZoomControls = false

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            webView.settings.safeBrowsingEnabled = true
        }

       // webView.webChromeClient = object : WebChromeClient() {
//            override fun onConsoleMessage(consoleMessage: ConsoleMessage): Boolean {
//                Log.d(
//                    "MyWebView",
//                    "JS: ${consoleMessage.message()} @${consoleMessage.sourceId()}:${consoleMessage.lineNumber()}"
//                )
//                return true
//            }
        //}

        webView.webViewClient = object : WebViewClient() {              
//            override fun shouldOverrideUrlLoading(
//                view: WebView?,
//                request: WebResourceRequest?
//            ): Boolean {
//                Log.d(
//                    "MyWebView",
//                    "shouldOverrideUrlLoading: url=${request?.url} isMainFrame=${request?.isForMainFrame}"
//                )
//                return false
//            }

//            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
//                Log.d("MyWebView", "onPageStarted: $url")
//            }

            override fun onPageFinished(view: WebView?, url: String?) {
                //Log.d("MyWebView", "onPageFinished: $url")
                view?.post {
                    view.evaluateJavascript(
                        "window.forceLeafletLayout && window.forceLeafletLayout();",
                        null
                    )
                }
                view?.postDelayed(
                    {
                        view.evaluateJavascript(
                            "window.forceLeafletLayout && window.forceLeafletLayout();",
                            null
                        )
                    },
                    250
                )
                view?.postDelayed(
                    {
                        view.evaluateJavascript(
                            "window.forceLeafletLayout && window.forceLeafletLayout();",
                            null
                        )
                    },
                    1000
                )
            }

//            override fun onReceivedError(
//                view: WebView?,
//                request: WebResourceRequest?,
//                error: WebResourceError?
//            ) {
//                Log.e(
//                    "MyWebView",
//                    "onReceivedError: url=${request?.url} isMainFrame=${request?.isForMainFrame} code=${error?.errorCode} desc=${error?.description}"
//                )
//            }

//            override fun onReceivedHttpError(
//                view: WebView?,
//                request: WebResourceRequest?,
//                errorResponse: WebResourceResponse?
//            ) {
//                Log.e(
//                    "MyWebView",
//                    "onReceivedHttpError: url=${request?.url} isMainFrame=${request?.isForMainFrame} status=${errorResponse?.statusCode}"
//                )
//            }

//            override fun onReceivedSslError(
//                view: WebView?,
//                handler: SslErrorHandler?,
//                error: SslError?
//            ) {
//                Log.e(
//                    "MyWebView",
//                    "onReceivedSslError: primaryError=${error?.primaryError} url=${error?.url}"
//                )
//                //handler?.proceed()
//            }
        }

        webView.loadDataWithBaseURL(
            weatherApiBaseUrl,
            html,
            "text/html",
            "utf-8",
            null
        )
    }

    AndroidView(
        factory = { webView },
        modifier = modifier
    )
}
