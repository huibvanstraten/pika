package com.hvs.plugin.testanimation.phase

import com.hvs.plugin.anchor.AnchorSpace
import com.hvs.plugin.testanimation.audio.SoundId
import java.awt.Image

data class PhaseSpec(
    val frames: List<Image>,
    val motion: MotionSpec,
    val duration: DurationSpec,
    val easing: Easing = Easing.LINEAR,
    val anchor: Anchor = Anchor.BOTTOM_CENTER,
    val anchorSpace: AnchorSpace = AnchorSpace.SCREEN,
    val onComplete: PhaseCompletion = PhaseCompletion.NEXT,
    val renderTarget: RenderTarget = RenderTarget.TOOL_WINDOW,
    val frameRate: FrameRate = FrameRate.FPS_12,
    val renderSizePercentage: RenderSizePercentage? = null,
    val scale: ScaleSpec = ScaleSpec(),
    val onStartSound: SoundId? = null,
    val onEndSound: SoundId? = null
)

enum class FrameRate(val msPerFrame: Int) {
    FPS_6(166),
    FPS_8(125),
    FPS_12(83),
    FPS_15(66),
    FPS_24(41)
}



