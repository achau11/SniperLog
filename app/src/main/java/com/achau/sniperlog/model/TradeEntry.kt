package com.achau.sniperlog.model

import kotlin.math.abs

enum class Direction { LONG, SHORT, }
enum class Session { ASIAN, LONDON, NEW_YORK }
enum class Outcome { WIN, LOSS, BREAKEVEN }


data class TradeEntry(
    val id: Int,
    val symbol: String,
    val direction: Direction,
    val entry: Double,
    val stop: Double,
    val target: Double,
    val resultR: Double,
    val session: Session,
) {
    init {
        require(entry != stop) { "Stop can't equal entry" }
    }

    val outcome: Outcome
        get() = when {
            resultR > 0.0 -> Outcome.WIN
            resultR < 0.0 -> Outcome.LOSS
            else -> Outcome.BREAKEVEN
        }

    val plannedR: Double
        get() = abs(target - entry) / abs(entry - stop)
}