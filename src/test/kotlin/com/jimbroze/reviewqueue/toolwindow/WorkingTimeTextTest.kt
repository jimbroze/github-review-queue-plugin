package com.jimbroze.reviewqueue.toolwindow

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Duration

class WorkingTimeTextTest {

    private val eightHourDay = Duration.ofHours(8)

    @Test
    fun `less than a working day is shown in hours and minutes`() {
        assertEquals("7 hours 55 minutes", WorkingTimeText.of(Duration.ofMinutes(7 * 60 + 59), eightHourDay))
    }

    @Test
    fun `less than an hour is shown in minutes`() {
        assertEquals("45 minutes", WorkingTimeText.of(Duration.ofMinutes(45), eightHourDay))
    }

    @Test
    fun `no working time is less than a minute`() {
        assertEquals("less than a minute", WorkingTimeText.of(Duration.ZERO, eightHourDay))
    }

    @Test
    fun `exactly one working day is 1 work day`() {
        assertEquals("1 work day", WorkingTimeText.of(eightHourDay, eightHourDay))
    }

    @Test
    fun `work days are followed by the remaining whole hours`() {
        assertEquals("2 work days 3 hours", WorkingTimeText.of(Duration.ofHours(2 * 8 + 3), eightHourDay))
    }

    @Test
    fun `work days drop the hours part when under an hour over`() {
        assertEquals("1 work day", WorkingTimeText.of(eightHourDay.plusMinutes(59), eightHourDay))
    }

    @Test
    fun `one remaining hour uses singular hour`() {
        assertEquals("2 work days 1 hour", WorkingTimeText.of(Duration.ofHours(2 * 8 + 1), eightHourDay))
    }

    @Test
    fun `a work day is as long as the configured working day`() {
        val shortDay = Duration.ofMinutes(7 * 60 + 30)

        assertEquals("1 work day", WorkingTimeText.of(shortDay, shortDay))
    }

    @Test
    fun `just under a configured working day stays in hours and minutes`() {
        val shortDay = Duration.ofMinutes(7 * 60 + 30)

        assertEquals("7 hours 25 minutes", WorkingTimeText.of(shortDay.minusMinutes(1), shortDay))
    }
}
