package com.jimbroze.reviewqueue.toolwindow

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Duration

class DurationTextTest {

    @Test
    fun `under a minute is less than a minute`() {
        assertEquals("less than a minute", DurationText.of(Duration.ofSeconds(59)))
    }

    @Test
    fun `a negative duration is less than a minute`() {
        assertEquals("less than a minute", DurationText.of(Duration.ofMinutes(-5)))
    }

    @Test
    fun `exactly one minute is 1 minute`() {
        assertEquals("1 minute", DurationText.of(Duration.ofMinutes(1)))
    }

    @Test
    fun `minutes below five are shown exactly`() {
        assertEquals("4 minutes", DurationText.of(Duration.ofMinutes(4).plusSeconds(59)))
    }

    @Test
    fun `minutes from five up are rounded down to five`() {
        assertEquals("40 minutes", DurationText.of(Duration.ofMinutes(42).plusSeconds(17)))
    }

    @Test
    fun `the last minute before an hour is rounded down to 55 minutes`() {
        assertEquals("55 minutes", DurationText.of(Duration.ofMinutes(59).plusSeconds(59)))
    }

    @Test
    fun `exactly one hour is 1 hour`() {
        assertEquals("1 hour", DurationText.of(Duration.ofHours(1)))
    }

    @Test
    fun `exactly three hours has no minutes part`() {
        assertEquals("3 hours", DurationText.of(Duration.ofHours(3)))
    }

    @Test
    fun `hours are followed by minutes rounded down to five`() {
        assertEquals("1 hour 55 minutes", DurationText.of(Duration.ofHours(1).plusMinutes(59)))
    }

    @Test
    fun `hours are followed by minutes below five shown exactly`() {
        assertEquals("3 hours 4 minutes", DurationText.of(Duration.ofHours(3).plusMinutes(4)))
    }

    @Test
    fun `the last minute before a day is 23 hours 55 minutes`() {
        assertEquals("23 hours 55 minutes", DurationText.of(Duration.ofHours(23).plusMinutes(59)))
    }

    @Test
    fun `exactly one day is 1 day`() {
        assertEquals("1 day", DurationText.of(Duration.ofDays(1)))
    }

    @Test
    fun `days are followed by whole hours`() {
        assertEquals("1 day 5 hours", DurationText.of(Duration.ofDays(1).plusHours(5).plusMinutes(30)))
    }

    @Test
    fun `days drop the hours part when under an hour over`() {
        assertEquals("2 days", DurationText.of(Duration.ofDays(2).plusMinutes(59)))
    }

    @Test
    fun `one hour past a day uses singular hour`() {
        assertEquals("3 days 1 hour", DurationText.of(Duration.ofDays(3).plusHours(1)))
    }

    @Test
    fun `long waits are still counted in days`() {
        assertEquals("45 days", DurationText.of(Duration.ofDays(45)))
    }
}
