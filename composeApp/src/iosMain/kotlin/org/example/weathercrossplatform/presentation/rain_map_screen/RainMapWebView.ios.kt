package org.example.weathercrossplatform.presentation.rain_map_screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitInteropProperties
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.readValue
import platform.CoreGraphics.CGRectZero
import platform.Foundation.NSURL
import platform.WebKit.WKWebView
import platform.WebKit.WKWebViewConfiguration

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun RainMapWebView(
    latitude: Double,
    longitude: Double,
    zoom: Int,
    date: String,
    hour: String,
    modifier: Modifier
) {
    val html = buildRainMapHtmlIos(
        latitude = latitude,
        longitude = longitude,
        zoom = zoom,
        date = date,
        hour = hour
    )
    UIKitView(
        factory = {
            WKWebView(
                frame = CGRectZero.readValue(),
                configuration = WKWebViewConfiguration()
            )
        },
        modifier = modifier,
        update = { webView ->
            webView.loadHTMLString(
                string = html,
                baseURL = NSURL.URLWithString("https://weathermaps.weatherapi.com/")
            )
        },
        onRelease = { },
        properties = UIKitInteropProperties(
            isInteractive = true,
            isNativeAccessibilityEnabled = true
        )
    )
}
