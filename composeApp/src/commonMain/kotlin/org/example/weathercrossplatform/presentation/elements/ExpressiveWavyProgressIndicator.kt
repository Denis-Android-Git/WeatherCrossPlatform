package org.example.weathercrossplatform.presentation.elements

import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ExpressiveWavyProgressIndicator(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    wavelength: Dp = 5.dp,
    waveSpeed: Dp = 5.dp,
) {
    CircularWavyProgressIndicator(
        modifier = modifier,
        color = color,
        wavelength = wavelength,
        waveSpeed = waveSpeed,
    )
}
