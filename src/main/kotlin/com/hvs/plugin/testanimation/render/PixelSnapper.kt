package com.hvs.plugin.testanimation.render

import kotlin.math.roundToInt

/**
 * Snap a user-space coordinate to the nearest device pixel.
 * On 2.0 scale, this allows .5 user units (== 1 device px).
 */

object PixelSnapper {
    fun snapPointToDevicePixels(
        xUser: Double,
        yUser: Double,
        dpiScale: Double
    ): Pair<Int, Int> {
        val sx = snapToDevicePixel(xUser, dpiScale)
        val sy = snapToDevicePixel(yUser, dpiScale)
        return sx.roundToInt() to sy.roundToInt()
    }

    private fun snapToDevicePixel(valueUserSpace: Double, dpiScale: Double): Double =
        (valueUserSpace * dpiScale).roundToInt() / dpiScale
}