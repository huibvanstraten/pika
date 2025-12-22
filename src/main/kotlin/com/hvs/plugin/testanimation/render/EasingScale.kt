package com.hvs.plugin.testanimation.render

import com.hvs.plugin.testanimation.phase.PhaseSpec

object EasingScale {

    fun scaleFactor(
        spec: PhaseSpec,
        easedProgress: Double
    ): Double {
        val from = spec.scale.fromPercentage / 100.0
        val to = spec.scale.toPercentage / 100.0

        return lerp(from, to, easedProgress)
    }

    private fun lerp(a: Double, b: Double, t: Double): Double = a + (b - a) * t
}
