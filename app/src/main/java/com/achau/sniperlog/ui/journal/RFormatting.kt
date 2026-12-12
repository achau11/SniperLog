package com.achau.sniperlog.ui.journal

import java.util.Locale
import kotlin.math.abs

internal fun formatR(r: Double): String = when {
    r > 0.0 -> "+%.1fR".format(Locale.ROOT, r)
    r < 0.0 -> "−%.1fR".format(Locale.ROOT, abs(r))
    else -> "0.0R"
}
