package com.achau.sniperlog.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.achau.sniperlog.R

private val Defaults = Typography()

val Inter = FontFamily(
   Font(R.font.inter_regular, FontWeight.Normal),
   Font(R.font.inter_medium, FontWeight.Medium),
   Font(R.font.inter_semibold, FontWeight.SemiBold),
   Font(R.font.inter_bold, FontWeight.Bold),
)

val JetBrainsMono = FontFamily(
   Font(R.font.jetbrains_mono_bold, FontWeight.Bold),
   Font(R.font.jetbrains_mono_medium, FontWeight.Medium),
)

val Typography = Typography(
   displayLarge = Defaults.displayLarge.copy(fontFamily = Inter),
   displayMedium = Defaults.displayMedium.copy(fontFamily = Inter),
   displaySmall = Defaults.displaySmall.copy(fontFamily = Inter),
   headlineLarge = Defaults.headlineLarge.copy(fontFamily = Inter),
   headlineMedium = Defaults.headlineMedium.copy(fontFamily = Inter),
   headlineSmall = Defaults.headlineSmall.copy(fontFamily = Inter),
   titleLarge = Defaults.titleLarge.copy(fontFamily = Inter),
   titleMedium = Defaults.titleMedium.copy(fontFamily = Inter),
   titleSmall = Defaults.titleSmall.copy(fontFamily = Inter),
   bodyLarge = Defaults.bodyLarge.copy(fontFamily = Inter),
   bodyMedium = Defaults.bodyMedium.copy(fontFamily = Inter),
   bodySmall = Defaults.bodySmall.copy(fontFamily = Inter),
   labelLarge = Defaults.labelLarge.copy(fontFamily = Inter),
   labelMedium = Defaults.labelMedium.copy(fontFamily = Inter),
   labelSmall = Defaults.labelSmall.copy(fontFamily = Inter),
)