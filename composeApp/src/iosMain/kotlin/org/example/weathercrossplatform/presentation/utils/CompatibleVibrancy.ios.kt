package org.example.weathercrossplatform.presentation.utils

import com.kashif_e.backdrop.BackdropEffectScope
import org.jetbrains.skia.ColorFilter
import org.jetbrains.skia.ColorMatrix
import org.jetbrains.skia.ImageFilter

actual fun BackdropEffectScope.compatibleVibrancy() {
    // Same 4x5 saturation matrix as backdrop's vibrancy (saturation = 1.5),
    // built with ColorMatrix(FloatArray). The library calls ColorMatrix(*floats),
    // and that vararg constructor is gone in the Skiko shipped with Compose 1.13.
    val saturation = 1.5f
    val contrast = 1f
    val brightness = 0f
    val invSat = 1f - saturation
    val r = 0.213f * invSat
    val g = 0.715f * invSat
    val b = 0.072f * invSat
    val translate = 0.5f - contrast * 0.5f + brightness
    val colorMatrix = ColorMatrix(
        floatArrayOf(
            contrast * r + contrast * saturation, contrast * g, contrast * b, 0f, translate,
            contrast * r, contrast * g + contrast * saturation, contrast * b, 0f, translate,
            contrast * r, contrast * g, contrast * b + contrast * saturation, 0f, translate,
            0f, 0f, 0f, 1f, 0f,
        )
    )
    val filter = ColorFilter.makeMatrix(colorMatrix)
    imageFilter = ImageFilter.makeColorFilter(filter, imageFilter, null)
}
