package com.hvs.plugin.testanimation.runtime

import com.hvs.plugin.testanimation.phase.PhaseCompletion
import com.hvs.plugin.testanimation.phase.PhaseSpec

class PhaseSequenceExecutor(
    private val phases: List<PhaseSpec>,
    startX: Int,
    startY: Int,
    private val startPhase: (
        phase: PhaseSpec,
        startX: Int,
        startY: Int,
        onComplete: (PhaseCompletion, Int, Int) -> Unit
    ) -> Unit,
    private val onLastPhaseStarted: () -> Unit,
    private val onSequenceComplete: () -> Unit
) {
    private var index = 0
    private var currentX = startX
    private var currentY = startY

    fun start() {
        runNext()
    }

    private fun runNext() {
        if (index >= phases.size) {
            onSequenceComplete()
            return
        }

        val phase = phases[index]

        if (index == phases.lastIndex) {
            onLastPhaseStarted()
        }

        startPhase(
            phase,
            currentX,
            currentY
        ) { completion, x, y ->
            currentX = x
            currentY = y

            when (completion) {
                PhaseCompletion.NEXT -> {
                    index++
                    runNext()
                }
                PhaseCompletion.HOLD -> Unit
                PhaseCompletion.TERMINATE -> {
                    onSequenceComplete()
                }
            }
        }
    }
}

