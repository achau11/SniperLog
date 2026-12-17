package com.achau.sniperlog.ui.journal

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.achau.sniperlog.model.Direction
import com.achau.sniperlog.model.Outcome
import com.achau.sniperlog.model.Session
import com.achau.sniperlog.model.TradeEntry
import com.achau.sniperlog.model.sampleEntries
import com.achau.sniperlog.ui.theme.JetBrainsMono
import com.achau.sniperlog.ui.theme.OutcomeColors
import com.achau.sniperlog.ui.theme.SniperLogTheme
import com.achau.sniperlog.ui.theme.TradeColors
import com.achau.sniperlog.ui.theme.tradeColors

@Composable
fun TradeCard(
   entry: TradeEntry,
   expanded: Boolean,
   onClick: () -> Unit,
   modifier: Modifier = Modifier,
) {
   Card(
      onClick = onClick,
      modifier = modifier.fillMaxWidth(),
   ) {
      Column(
         modifier = Modifier.padding(16.dp),
         verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
         TradeHeader(entry)
         if (expanded) {
            TradeDetails(entry)
         }
      }
   }
}

@Composable
private fun TradeHeader(entry: TradeEntry) {
   val outcomeColors = MaterialTheme.tradeColors.forOutcome(entry.outcome)

   Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalAlignment = Alignment.CenterVertically,
   ) {
      Column(modifier = Modifier.weight(1f)) {
         Text(
            text = "${entry.symbol} · ${entry.direction.label}",
            style = MaterialTheme.typography.titleMedium,
         )
         Text(
            text = entry.session.label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
         )
      }

      Text(
         text = formatR(entry.resultR),
         style = MaterialTheme.typography.titleMedium,
         fontFamily = JetBrainsMono,
         color = outcomeColors.text,
      )
   }
}

@Composable
private fun TradeDetails(entry: TradeEntry) {
   Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
         LabeledValue("Entry", "${entry.entryPrice}", Modifier.weight(1f))
         LabeledValue("Stop", "${entry.stopPrice}", Modifier.weight(1f))
         LabeledValue("Target", "${entry.targetPrice}", Modifier.weight(1f))
      }
      Row(
         modifier = Modifier.fillMaxWidth(),
         horizontalArrangement = Arrangement.SpaceBetween,
      ) {
         Text(
            text = "Planned",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
         )
         Text(
            text = formatR(entry.plannedR),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = JetBrainsMono
         )
      }
   }
}

@Composable
private fun LabeledValue(
   label: String,
   value: String,
   modifier: Modifier = Modifier,
) {
   Column(modifier = modifier) {
      Text(
         text = label,
         style = MaterialTheme.typography.bodySmall,
         color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Text(
         text = value,
         style = MaterialTheme.typography.bodyLarge,
         fontFamily = JetBrainsMono
      )
   }
}

private fun TradeColors.forOutcome(outcome: Outcome): OutcomeColors =
   when (outcome) {
      Outcome.WIN -> win
      Outcome.LOSS -> loss
      Outcome.BREAKEVEN -> be
   }

private val Direction.label: String
   get() = when (this) {
      Direction.LONG -> "Long"
      Direction.SHORT -> "Short"
   }

private val Session.label: String
   get() = when (this) {
      Session.ASIAN -> "Asian"
      Session.LONDON -> "London"
      Session.NEW_YORK -> "New York"
   }

@Preview(name = "Expanded", showBackground = true)
@Composable
private fun TradeCardExpandedPreview() {
   SniperLogTheme {
      TradeCard(entry = sampleEntries[0], expanded = true, onClick = {})
   }
}

@Preview(name = "Collapsed", showBackground = true)
@Composable
private fun TradeCardCollapsedPreview() {
   SniperLogTheme {
      TradeCard(entry = sampleEntries[0], expanded = false, onClick = {})
   }
}

@Preview(name = "Loss", showBackground = true)
@Composable
private fun TradeCardLossPreview() {
   SniperLogTheme {
      TradeCard(entry = sampleEntries[1], expanded = false, onClick = {})
   }
}