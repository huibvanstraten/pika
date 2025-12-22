package com.hvs.plugin.testanimation.overlay.debug

import com.hvs.plugin.testanimation.phase.MotionSpec

data class PhaseDebugSnapshot(
    val startX: Int,
    val startY: Int,
    val motion: MotionSpec
)