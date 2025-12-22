package com.hvs.plugin.testanimation.port

import com.hvs.plugin.testanimation.phase.PhaseCompletion
import com.hvs.plugin.testanimation.phase.PhaseSpec

interface OverlayPort {

    fun attachToolWindowOverlay()

    fun detachToolWindowOverlay()

    fun showScreenBanner()

    fun startPhase(
        phase: PhaseSpec,
        startX: Int,
        startY: Int,
        onComplete: (PhaseCompletion, Int, Int) -> Unit
    )
}