package com.tuma.tumaprepaid.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = TumaBlue,
    onPrimary = TumaWhite,
    primaryContainer = TumaBlueLight,
    onPrimaryContainer = TumaBlueDark,
    secondary = TumaGray,
    onSecondary = TumaWhite,
    secondaryContainer = TumaLightGray,
    onSecondaryContainer = TumaBlack,
    background = TumaWhite,
    onBackground = TumaBlack,
    surface = TumaWhite,
    onSurface = TumaBlack,
    surfaceVariant = TumaSurface,
    onSurfaceVariant = TumaGray,
    outline = TumaDivider,
    error = TumaRed,
    onError = TumaWhite,
)

@Composable
fun TumaPrepaidTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
