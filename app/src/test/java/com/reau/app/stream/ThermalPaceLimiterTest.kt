package com.reau.app.stream

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ThermalPaceLimiterTest {
    @Test
    fun `heat lowers pace immediately and cool recovery waits thirty seconds`() {
        val limiter = ThermalPaceLimiter(6)
        limiter.update(4, 1_000L)
        assertEquals(4, limiter.limit(6))
        assertEquals(2, limiter.limit(2))
        assertTrue(limiter.isRestricted)
        limiter.update(6, 2_000L)
        limiter.update(6, 31_999L)
        assertEquals(4, limiter.cap)
        limiter.update(6, 32_000L)
        assertEquals(6, limiter.cap)
        assertFalse(limiter.isRestricted)
    }

    @Test
    fun `heat interrupts a pending recovery and the original ceiling is respected`() {
        val limiter = ThermalPaceLimiter(6)
        limiter.update(4, 0L)
        limiter.update(6, 1_000L)
        limiter.update(4, 29_000L)
        limiter.update(99, 30_000L)
        limiter.update(6, 59_999L)
        assertEquals(4, limiter.cap)
        limiter.update(99, 60_000L)
        assertEquals(6, limiter.cap)
    }
}
