package com.hvs.plugin.testanimation

import com.hvs.plugin.anchor.AnchorSpace
import com.hvs.plugin.testanimation.assets.AnimationAsset
import com.hvs.plugin.testanimation.assets.FrameLoader
import com.hvs.plugin.testanimation.audio.SoundId
import com.hvs.plugin.testanimation.orchestrator.AnimationOrchestrator
import com.hvs.plugin.testanimation.phase.Anchor
import com.hvs.plugin.testanimation.phase.DurationSpec
import com.hvs.plugin.testanimation.phase.Easing
import com.hvs.plugin.testanimation.phase.FrameRate
import com.hvs.plugin.testanimation.phase.MotionSpec
import com.hvs.plugin.testanimation.phase.PhaseSpec
import com.hvs.plugin.testanimation.phase.RenderSizePercentage
import com.hvs.plugin.testanimation.phase.RenderTarget

object TestSuccessAnimationFactory {

    fun create(): AnimationOrchestrator {

        val run = PhaseSpec(
            frames = FrameLoader.load(AnimationAsset.RUN),
            motion = MotionSpec.Velocity(vx = -5, vy = 0),
            duration = DurationSpec.Distance(700),
            easing = Easing.EASE_OUT,
            renderTarget = RenderTarget.TOOL_WINDOW,
            anchor = Anchor.BOTTOM_CENTER,
            anchorSpace = AnchorSpace.TOOL_WINDOW,
            frameRate = FrameRate.FPS_12,
            renderSizePercentage = RenderSizePercentage(300)
        )

        val idle = PhaseSpec(
            frames = FrameLoader.load(AnimationAsset.IDLE),
            motion = MotionSpec.None,
            duration = DurationSpec.Time(500),
            renderTarget = RenderTarget.TOOL_WINDOW,
            anchor = Anchor.BOTTOM_CENTER,
            anchorSpace = AnchorSpace.TOOL_WINDOW,
            frameRate = FrameRate.FPS_6,
            renderSizePercentage = RenderSizePercentage(300)
        )

        val victory = PhaseSpec(
            frames = FrameLoader.load(AnimationAsset.VICTORY),
            motion = MotionSpec.None,
            duration = DurationSpec.Frames(1),
            renderTarget = RenderTarget.TOOL_WINDOW,
            anchor = Anchor.BOTTOM_CENTER,
            anchorSpace = AnchorSpace.TOOL_WINDOW,
            frameRate = FrameRate.FPS_6,
            onStartSound = SoundId.VICTORY_END,
            renderSizePercentage = RenderSizePercentage(300),
        )

        val jump = PhaseSpec(
            frames = FrameLoader.load(AnimationAsset.JUMP),
            motion = MotionSpec.None,
            duration = DurationSpec.Frames(1),
            easing = Easing.EASE_IN,
            renderTarget = RenderTarget.TOOL_WINDOW,
            anchor = Anchor.BOTTOM_CENTER,
            anchorSpace = AnchorSpace.TOOL_WINDOW,
            frameRate = FrameRate.FPS_15,
            renderSizePercentage = RenderSizePercentage(300),
        )

        val float = PhaseSpec(
            frames = FrameLoader.load(AnimationAsset.FLOAT),
            motion = MotionSpec.Velocity(0, -8),
            duration = DurationSpec.Distance(1000),
            easing = Easing.EASE_IN,
            renderTarget = RenderTarget.SCREEN,
            anchor = Anchor.BOTTOM_CENTER,
            anchorSpace = AnchorSpace.SCREEN,
            frameRate = FrameRate.FPS_12,
            onStartSound = SoundId.FLOAT,
            renderSizePercentage = RenderSizePercentage(300),
        )

        return AnimationOrchestrator(listOf(run, idle, victory, jump, float))
    }
}
