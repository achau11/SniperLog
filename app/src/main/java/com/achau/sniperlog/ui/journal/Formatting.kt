package com.achau.sniperlog.ui.journal

import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

internal fun formatR(r: Double): String = when {
   r > 0.0 -> "+%.1fR".format(Locale.ROOT, r)
   r < 0.0 -> "−%.1fR".format(Locale.ROOT, abs(r))
   else -> "0.0R"
}

internal fun formatPercent(fraction: Double?): String =
   fraction?.let { "${(it * 100).roundToInt()}%" } ?: "—"

internal fun countLabel(count: Int, singular: String, plural: String = "${singular}s"): String =
   "$count ${if (count == 1) singular else plural}"