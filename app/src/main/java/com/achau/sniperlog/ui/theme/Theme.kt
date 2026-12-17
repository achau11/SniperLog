package com.achau.sniperlog.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

//TODO: Dark scheme

private val LightColorScheme = lightColorScheme(
   primary = Blue,
   onPrimary = SurfaceWhite,
   primaryContainer = BlueSoft,
   onPrimaryContainer = Blue,
   secondaryContainer = BlueSoft,
   onSecondaryContainer = Blue,
   background = Paper,
   onBackground = Ink,
   surface = SurfaceWhite,
   onSurface = Ink,
   onSurfaceVariant = InkMuted,
   surfaceContainerHighest = SurfaceWhite,
   inverseSurface = Ink,
   inverseOnSurface = SurfaceWhite,
)

@Composable
fun SniperLogTheme(content: @Composable () -> Unit) {
   CompositionLocalProvider(LocalTradeColors provides LightTradeColors) {
      MaterialTheme(
         colorScheme = LightColorScheme,
         typography = Typography,
         content = content
      )
   }
}

