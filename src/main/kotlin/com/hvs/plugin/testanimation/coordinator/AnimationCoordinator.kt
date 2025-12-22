package com.hvs.plugin.testanimation.coordinator

import com.hvs.plugin.MusicPlayer
import com.hvs.plugin.intellij.IntelliJAnchorBoundsProviders
import com.hvs.plugin.settings.SettingsState
import com.hvs.plugin.testanimation.assets.BannerAssets
import com.hvs.plugin.testanimation.assets.SoundAsset
import com.hvs.plugin.testanimation.orchestrator.AnimationOrchestrator
import com.hvs.plugin.testanimation.overlay.DebugOverlay
import com.hvs.plugin.testanimation.overlay.ScreenBannerOverlay
import com.hvs.plugin.testanimation.overlay.ScreenOverlay
import com.hvs.plugin.testanimation.overlay.ToolWindowOverlay
import com.hvs.plugin.testanimation.overlay.debug.PhaseDebugAdapter
import com.hvs.plugin.testanimation.phase.PhaseCompletion
import com.hvs.plugin.testanimation.phase.PhaseSpec
import com.hvs.plugin.testanimation.phase.RenderTarget
import com.hvs.plugin.testanimation.runtime.PhaseSequenceExecutor
import javax.swing.JComponent

class AnimationCoordinator(
    private val toolWindowParent: JComponent,
    private val orchestrator: AnimationOrchestrator
) {

    // --------------------------------------------------
    // Settings / flags
    // --------------------------------------------------

    private val settings = SettingsState.getInstance()

    private val debugEnabled: Boolean =
        java.lang.Boolean.getBoolean("hvs.plugin.animation.debug")
    // run with -Dhvs.plugin.animation.debug=true


    // --------------------------------------------------
    // Anchor bounds providers
    // --------------------------------------------------

    private val toolWindowBoundsProvider =
        IntelliJAnchorBoundsProviders.forComponent(toolWindowParent)

    private val screenBoundsProvider =
        IntelliJAnchorBoundsProviders.forScreen {
            toolWindowParent.locationOnScreen
        }

    // --------------------------------------------------
    // Overlays
    // --------------------------------------------------

    private val toolWindowOverlay =
        ToolWindowOverlay(toolWindowBoundsProvider)

    private val screenOverlay =
        ScreenOverlay(screenBoundsProvider)

    private val debugOverlay =
        if (debugEnabled)
            DebugOverlay(
                PhaseDebugAdapter { toolWindowOverlay.executorForDebug() }
            )
        else null

    // --------------------------------------------------
    // Entry point
    // --------------------------------------------------

    fun start() {
        if (!settings.enabled) return

        MusicPlayer.playLoop(SoundAsset.BACKGROUND_MUSIC)

        attachToolWindowOverlay()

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
            startPhase = ::startPhase,
            onSequenceComplete = {
                MusicPlayer.stop()
                detachToolWindowOverlay()
            }
        ).start()

    }


    // --------------------------------------------------
    // Phase execution routing
    // --------------------------------------------------

    private fun startPhase(
        phase: PhaseSpec,
        startX: Int,
        startY: Int,
        onComplete: (PhaseCompletion, Int, Int) -> Unit
    ) {
        when (phase.renderTarget) {

            RenderTarget.SCREEN -> {
                showScreenBanner()
                detachToolWindowOverlay()

                val screenPoint = toolWindowParent.locationOnScreen
                val screenX = screenPoint.x + startX
                val screenY = screenPoint.y + startY

                screenOverlay.startPhase(
                    phase = phase,
                    startX = screenX,
                    startY = screenY,
                    onComplete = onComplete
                )
            }

            RenderTarget.TOOL_WINDOW -> {
                toolWindowOverlay.startPhase(
                    phase = phase,
                    startX = startX,
                    startY = startY,
                    onComplete = onComplete
                )
            }
        }
    }

    // --------------------------------------------------
    // Overlay lifecycle
    // --------------------------------------------------

    private fun attachToolWindowOverlay() {
        toolWindowParent.layout = null

        toolWindowOverlay.setBounds(
            0,
            0,
            toolWindowParent.width,
            toolWindowParent.height
        )

        toolWindowParent.add(toolWindowOverlay)
        toolWindowParent.setComponentZOrder(toolWindowOverlay, 0)

        debugOverlay?.let {
            toolWindowParent.add(it)
            toolWindowParent.setComponentZOrder(it, 0)
        }

        toolWindowParent.repaint()
    }

    private fun detachToolWindowOverlay() {
        toolWindowParent.remove(toolWindowOverlay)
        debugOverlay?.let { toolWindowParent.remove(it) }
        toolWindowParent.repaint()
    }

    // --------------------------------------------------
    // Side effects
    // --------------------------------------------------

    private fun showScreenBanner() {
        ScreenBannerOverlay(
            image = BannerAssets.TESTS_PASSED
        ).showCentered()
    }
}
