package com.achau.sniperlog.model

data class TradeSummary(
   val totalR: Double,
   val wins: Int,
   val breakevens: Int,
   val losses: Int,
) {
   val tradeCount: Int
      get() = wins + breakevens + losses

   val winRate: Double?
      get() = if (tradeCount == 0) null else wins.toDouble() / tradeCount
}

fun List<TradeEntry>.summarize(): TradeSummary =
   TradeSummary(
      totalR = sumOf { it.resultR },
      wins = count { it.outcome == Outcome.WIN },
      breakevens = count { it.outcome == Outcome.BREAKEVEN },
      losses = count { it.outcome == Outcome.LOSS },
   )