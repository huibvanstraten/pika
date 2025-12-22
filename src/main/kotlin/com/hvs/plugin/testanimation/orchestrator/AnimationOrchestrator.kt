package com.hvs.plugin.testanimation.orchestrator

import com.hvs.plugin.testanimation.phase.PhaseSpec

class AnimationOrchestrator(
    private val phases: List<PhaseSpec>
) {

    private var started = false

    fun start(): List<PhaseSpec> {
        started = true
        return phases
    }

    fun next(): List<PhaseSpec> =
        emptyList()
}
