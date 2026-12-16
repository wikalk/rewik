package com.reau.app.stream

/**
 * Rewik: lower the normal projection pace immediately when thermal pressure rises.
 * Restore only after a continuous cool interval; never exceed the ceiling of the
 * encoder that was started. No restart, new codec or resolution change is needed.
 */
internal class ThermalPaceLimiter(private val ceiling: Int) {
    var cap: Int = ceiling
        private set

    private var recoverySinceMs: Long? = null

    val isRestricted: Boolean get() = cap < ceiling

    fun limit(fps: Int): Int = minOf(fps, cap)

    fun update(requested: Int, nowMs: Long) {
        val wanted = requested.coerceIn(1, ceiling)
        if (wanted <= cap) {
            cap = wanted
            recoverySinceMs = null
            return
        }
        val since = recoverySinceMs ?: nowMs.also { recoverySinceMs = it }
        if (nowMs - since >= RECOVERY_MS) {
            cap = wanted
            recoverySinceMs = null
        }
    }

    companion object {
        internal const val RECOVERY_MS = 30_000L
    }
}
