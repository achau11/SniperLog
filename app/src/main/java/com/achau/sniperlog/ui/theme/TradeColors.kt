package com.achau.sniperlog.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class OutcomeColors(val background: Color, val text: Color)

data class TradeColors(
   val win: OutcomeColors,
   val loss: OutcomeColors,
   val be: OutcomeColors
)

val LightTradeColors = TradeColors(
   win = OutcomeColors(background = BlueSoft, text = Blue),
   loss = OutcomeColors(background = PaperSoft, text = Maroon),
   be = OutcomeColors(background = Gray, text = Ink)
)

val LocalTradeColors = staticCompositionLocalOf { LightTradeColors }

val MaterialTheme.tradeColors: TradeColors
   @Composable
   @ReadOnlyComposable
   get() = LocalTradeColors.current
