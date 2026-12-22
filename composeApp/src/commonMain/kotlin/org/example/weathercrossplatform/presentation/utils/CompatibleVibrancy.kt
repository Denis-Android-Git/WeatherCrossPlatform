package org.example.weathercrossplatform.presentation.utils

import com.kashif_e.backdrop.BackdropEffectScope

/**
 * Saturation boost used by liquid glass.
 *
 * On iOS this must not call [com.kashif_e.backdrop.effects.vibrancy]. That helper was
 * compiled against Skia's vararg `ColorMatrix` constructor, which Compose 1.13 removed
 * when `ColorMatrix` became a value class. Calling it throws
 * `IrLinkageError` during composition.
 */
expect fun BackdropEffectScope.compatibleVibrancy()
