package com.achau.sniperlog.ui.journal

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.achau.sniperlog.model.TradeEntry
import com.achau.sniperlog.model.sampleEntries
import com.achau.sniperlog.ui.theme.SniperLogTheme

@Composable
fun JournalScreen(
    entries: List<TradeEntry>,
    modifier: Modifier = Modifier,
) {
    var expandedIds by rememberSaveable { mutableStateOf(setOf<Int>()) }
    val totalR = entries.sumOf { it.resultR }

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text(
                text = "Total R: ${formatR(totalR)}",
                style = MaterialTheme.typography.titleMedium,
            )
        }
        items(entries, key = { it.id }) { entry ->
            TradeCard(
                entry = entry,
                expanded = entry.id in expandedIds,
                onClick = {
                    expandedIds = if (entry.id in expandedIds) {
                        expandedIds - entry.id
                    } else {
                        expandedIds + entry.id
                    }
                },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun JournalScreenPreview() {
    SniperLogTheme {
        JournalScreen(entries = sampleEntries)
    }
}
