package com.hvs.plugin.testanimation.runtime

import com.hvs.plugin.testanimation.phase.Easing
import com.hvs.plugin.testanimation.runtime.engines.EasingEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class EasingEngineTest {

    @Test
    fun `ease out ends at 1`() {
        val t = EasingEngine.apply(1f, Easing.EASE_OUT)
        assertEquals(1f, t)
    }

    @Test
    fun `ease in starts slow`() {
        assertTrue(
            EasingEngine.apply(0.2f, Easing.EASE_IN) <
                EasingEngine.apply(0.2f, Easing.LINEAR)
        )
    }
}
