package com.hvs.plugin.testanimation.overlay.debug

import com.hvs.plugin.testanimation.runtime.PhaseExecutor

class PhaseDebugAdapter(
    private val executorProvider: () -> PhaseExecutor?
) {

    fun snapshot(): PhaseDebugSnapshot? {
        val executor = executorProvider() ?: return null

        return PhaseDebugSnapshot(
            startX = executor.startXForDebug(),
            startY = executor.startYForDebug(),
            motion = executor.spec.motion
        )
    }
}
