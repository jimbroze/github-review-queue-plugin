package com.jimbroze.reviewqueue.toolwindow

import java.time.Duration

object WorkingTimeText {
    /** Returns [workingTime] as whole work days of [dayLength] plus remaining whole hours, e.g. "2 work days 3 hours"; below one work day, as [DurationText]. */
    fun of(workingTime: Duration, dayLength: Duration): String {
        val workDays = workingTime.dividedBy(dayLength)
        if (workDays < 1L) return DurationText.of(workingTime)
        val remainder = workingTime.minus(dayLength.multipliedBy(workDays))
        return DurationText.withRemainder(workDays, "work day", remainder.toHours(), "hour")
    }
}
