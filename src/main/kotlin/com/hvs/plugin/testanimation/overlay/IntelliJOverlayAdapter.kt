package com.hvs.plugin.testanimation.overlay

import com.hvs.plugin.intellij.IntelliJAnchorBoundsProviders
import com.hvs.plugin.testanimation.assets.BannerAssets
import com.hvs.plugin.testanimation.overlay.debug.DebugOverlay
import com.hvs.plugin.testanimation.overlay.debug.PhaseDebugAdapter
import com.hvs.plugin.testanimation.phase.PhaseCompletion
import com.hvs.plugin.testanimation.phase.PhaseSpec
import com.hvs.plugin.testanimation.phase.RenderTarget
import com.hvs.plugin.testanimation.port.OverlayPort
import javax.swing.JComponent

class IntelliJOverlayAdapter(
    private val toolWindowParent: JComponent,
    debugEnabled: Boolean
) : OverlayPort {

    private val toolWindowBoundsProvider =
        IntelliJAnchorBoundsProviders.forComponent(toolWindowParent)

    private val screenBoundsProvider =
        IntelliJAnchorBoundsProviders.forScreen {
            toolWindowParent.locationOnScreen
        }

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

    override fun attachToolWindowOverlay() {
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

    override fun detachToolWindowOverlay() {
        toolWindowParent.remove(toolWindowOverlay)
        debugOverlay?.let { toolWindowParent.remove(it) }
        toolWindowParent.repaint()
    }

    override fun showScreenBanner() {
        ScreenBannerOverlay(
            image = BannerAssets.TESTS_PASSED,
            graphicsConfiguration = screenOverlay.graphicsConfiguration,
        ).showCentered()
    }

    override fun startPhase(
        phase: PhaseSpec,
        startX: Int,
        startY: Int,
        onComplete: (PhaseCompletion, Int, Int) -> Unit
    ) {
        when (phase.renderTarget) {
            RenderTarget.SCREEN -> {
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
}
