package com.jimbroze.reviewqueue.toolwindow

import java.time.Duration

object DurationText {
    private const val MINUTE_STEP = 5L

    /**
     * Returns [duration] as its largest unit plus the next smaller one, e.g. "2 days 3 hours" or "3 hours 45 minutes".
     * Minutes are rounded down to five so the text rarely changes; anything under a minute is "less than a minute".
     */
    fun of(duration: Duration): String = when {
        duration.toDays() >= 1 -> withRemainder(duration.toDays(), "day", duration.toHours() % 24, "hour")
        duration.toHours() >= 1 -> withRemainder(duration.toHours(), "hour", roundedMinutes(duration.toMinutes() % 60), "minute")
        duration.toMinutes() >= 1 -> count(roundedMinutes(duration.toMinutes()), "minute")
        else -> "less than a minute"
    }

    internal fun withRemainder(amount: Long, unit: String, remainder: Long, remainderUnit: String): String =
        if (remainder == 0L) count(amount, unit) else "${count(amount, unit)} ${count(remainder, remainderUnit)}"

    internal fun count(amount: Long, unit: String): String =
        if (amount == 1L) "1 $unit" else "$amount ${unit}s"

    private fun roundedMinutes(minutes: Long): Long =
        if (minutes < MINUTE_STEP) minutes else minutes / MINUTE_STEP * MINUTE_STEP
}
