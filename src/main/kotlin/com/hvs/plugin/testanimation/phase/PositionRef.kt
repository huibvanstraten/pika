package com.hvs.plugin.testanimation.phase

sealed class PositionRef {

    object Current : PositionRef()

    data class Absolute(val x: Int, val y: Int) : PositionRef()

    data class RelativeToParent(
        val xRatio: Float,
        val yRatio: Float
    ) : PositionRef()
}
