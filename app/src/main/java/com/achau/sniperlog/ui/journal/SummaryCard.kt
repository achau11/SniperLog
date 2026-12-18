package com.achau.sniperlog.ui.journal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.achau.sniperlog.model.TradeEntry
import com.achau.sniperlog.model.TradeSummary
import com.achau.sniperlog.model.sampleEntries
import com.achau.sniperlog.model.summarize
import com.achau.sniperlog.ui.theme.JetBrainsMono
import com.achau.sniperlog.ui.theme.MutedGray
import com.achau.sniperlog.ui.theme.SniperLogTheme
import com.achau.sniperlog.ui.theme.tradeColors

@Composable
fun SummaryCard(summary: TradeSummary, modifier: Modifier = Modifier) {
   Surface(
      modifier = modifier.fillMaxWidth(),
      shape = RoundedCornerShape(20.dp),
      color = MaterialTheme.colorScheme.inverseSurface,
      contentColor = MaterialTheme.colorScheme.inverseOnSurface
   ) {
      Column(Modifier.padding(horizontal = 22.dp, vertical = 20.dp)) {
         Text(
            text = "THIS WEEK",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.4.sp,
            color = MutedGray
         )
         Text(
            text = formatR(summary.totalR),
            style = MaterialTheme.typography.displayMedium,
            fontFamily = JetBrainsMono,
            fontWeight = FontWeight.Bold
         )
         Row(
            modifier = Modifier.padding(top = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
         ) {
            SummaryChip("${formatPercent(summary.winRate)} win rate")
            SummaryChip(countLabel(summary.tradeCount, "trade"))
         }
         if(summary.tradeCount > 0) {
            OutcomeBar(summary, Modifier.padding(top = 14.dp, bottom = 6.dp))
         }
         Text(
            text = listOf(
               countLabel(summary.wins, "win"),
               countLabel(summary.breakevens, "breakeven"),
               countLabel(summary.losses, "loss", "losses"),
            ).joinToString(" · "),
            style = MaterialTheme.typography.bodySmall,
            color = MutedGray,
         )
      }
   }
}

@Composable
private fun SummaryChip(label: String) {
   Box(
      modifier = Modifier
         .height(32.dp)
         .background(Color.White.copy(alpha = 0.16f), CircleShape)
         .padding(horizontal = 14.dp),
      Alignment.Center
   ) {
      Text(label, style = MaterialTheme.typography.labelLarge)
   }
}

@Composable
private fun OutcomeBar(summary: TradeSummary, modifier: Modifier = Modifier){
   val colors = MaterialTheme.tradeColors
   Row(
      modifier.fillMaxWidth().height(6.dp),
      horizontalArrangement = Arrangement.spacedBy(3.dp)
   ) {
      BarSegment(summary.wins, colors.win.inverse)
      BarSegment(summary.breakevens, colors.be.inverse)
      BarSegment(summary.losses, colors.loss.inverse)
   }
}

@Composable
private fun RowScope.BarSegment(count: Int, color: Color) {
   if (count == 0) return
   Box(
      Modifier
         .weight(count.toFloat())
         .fillMaxHeight()
         .background(color, RoundedCornerShape(3.dp))
   )
}

@Preview(name = "Sample trades", showBackground = true, widthDp = 360)
@Composable
private fun SummaryCardPreview() {
   SniperLogTheme {
      SummaryCard(sampleEntries.summarize(), Modifier.padding(16.dp))
   }
}

@Preview(name = "No trades", showBackground = true, widthDp = 360)
@Composable
private fun EmptySummaryCardPreview() {
   SniperLogTheme {
      SummaryCard(emptyList<TradeEntry>().summarize(), Modifier.padding(16.dp))
   }
}
