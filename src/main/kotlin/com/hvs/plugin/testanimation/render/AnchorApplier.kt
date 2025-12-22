package com.hvs.plugin.testanimation.render

import com.hvs.plugin.testanimation.phase.Anchor

object AnchorApplier {
    fun apply(
        x: Int,
        y: Int,
        anchor: Anchor,
        renderSize: RenderSize
    ): Pair<Int, Int> {
        return when (anchor) {

            Anchor.TOP_LEFT -> x to y

            Anchor.CENTER -> (x - renderSize.width / 2) to (y - renderSize.height / 2)

            Anchor.BOTTOM_CENTER -> (x - renderSize.width / 2) to (y - renderSize.height)
        }
    }
}
