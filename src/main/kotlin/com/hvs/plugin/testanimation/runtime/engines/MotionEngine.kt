package com.hvs.plugin.testanimation.runtime.engines

import com.hvs.plugin.testanimation.phase.MotionSpec
import com.hvs.plugin.testanimation.phase.PositionRef
import kotlin.math.roundToInt

object MotionEngine {

    fun resolvePosition(
        motion: MotionSpec,
        startX: Int,
        startY: Int,
        elapsedMs: Int,
        easedProgress: Float,
        resolvePositionRef: (PositionRef) -> Pair<Int, Int>
    ): Pair<Int, Int> =
        when (motion) {

            MotionSpec.None ->
                startX to startY

            is MotionSpec.Translate -> {
                val (targetX, targetY) = resolvePositionRef(motion.to)
                val x = lerp(startX, targetX, easedProgress)
                val y = lerp(startY, targetY, easedProgress)
                x to y
            }

            is MotionSpec.Velocity -> {
                val dx = (motion.vx * elapsedMs) / 16
                val dy = (motion.vy * elapsedMs) / 16
                (startX + dx) to (startY + dy)
            }
        }

    private fun lerp(from: Int, to: Int, t: Float): Int =
        (from + (to - from) * t).roundToInt()
}
