package com.hvs.plugin.testanimation.coordinator

import com.hvs.plugin.settings.SettingsState
import com.hvs.plugin.testanimation.audio.IntelliJMusicAdapter
import com.hvs.plugin.testanimation.audio.MusicId
import com.hvs.plugin.testanimation.orchestrator.AnimationOrchestrator
import com.hvs.plugin.testanimation.overlay.IntelliJOverlayAdapter
import com.hvs.plugin.testanimation.port.MusicPort
import com.hvs.plugin.testanimation.port.OverlayPort
import com.hvs.plugin.testanimation.runtime.PhaseSequenceExecutor
import javax.swing.JComponent

class AnimationCoordinator(
    private val toolWindowParent: JComponent,
    private val orchestrator: AnimationOrchestrator,
) {

    private val settings = SettingsState.getInstance()

    private val debugEnabled =
        java.lang.Boolean.getBoolean("hvs.plugin.animation.debug")

    private val musicPort: MusicPort = IntelliJMusicAdapter()

    private val overlayPort: OverlayPort =
        IntelliJOverlayAdapter(toolWindowParent, debugEnabled)

    private var bannerTriggered = false

    fun start() {
        if (!settings.enabled) return

        musicPort.playLoop(MusicId.MESSENGER_BACKGROUND)
        overlayPort.attachToolWindowOverlay()

        val phases = orchestrator.start()

        val firstFrame = phases.first().frames.first()
        val spriteHeight = firstFrame.getHeight(null)

        val desiredY =
            (toolWindowParent.height * 0.85 - spriteHeight).toInt()

        val startY = desiredY.coerceAtLeast(0)

        PhaseSequenceExecutor(
            phases = phases,
            startX = toolWindowParent.width,
            startY = startY,
            startPhase = overlayPort::startPhase,
            onLastPhaseStarted = { onLastPhaseStarted() },
            onSequenceComplete = {

                overlayPort.detachToolWindowOverlay()
            }
        ).start()
    }

    private fun onLastPhaseStarted() {
        if (bannerTriggered) return
        bannerTriggered = true

        overlayPort.showScreenBanner()
        musicPort.stop(immediate = false)
    }
}