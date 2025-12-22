package com.hvs.plugin.testanimation.runtime.engines

import com.hvs.plugin.testanimation.phase.Easing

object EasingEngine {

    fun apply(t: Float, easing: Easing): Float =
        when (easing) {
            Easing.LINEAR -> t

            Easing.EASE_IN ->
                t * t

            Easing.EASE_OUT ->
                1f - (1f - t) * (1f - t)

            Easing.EASE_IN_OUT ->
                if (t < 0.5f) 2f * t * t
                else {
                    val inv = -2f * t + 2f
                    1f - (inv * inv) / 2f
                }
        }
}
