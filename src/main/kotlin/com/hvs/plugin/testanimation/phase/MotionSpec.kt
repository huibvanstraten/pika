package com.hvs.plugin.testanimation.phase

sealed class MotionSpec {

    object None : MotionSpec()

    data class Translate(
        val from: PositionRef,
        val to: PositionRef
    ) : MotionSpec()

    data class Velocity(
        val vx: Int,
        val vy: Int
    ) : MotionSpec()
}
