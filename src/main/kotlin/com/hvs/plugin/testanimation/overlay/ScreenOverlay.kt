package com.hvs.plugin.testanimation.overlay

import com.hvs.plugin.anchor.AnchorBoundsProvider
import com.hvs.plugin.anchor.IntelliJAnchorBoundsProvider
import com.hvs.plugin.testanimation.phase.PhaseCompletion
import com.hvs.plugin.testanimation.phase.PhaseSpec
import java.awt.Color
import java.awt.Graphics
import java.awt.Graphics2D
import java.awt.GraphicsConfiguration
import javax.swing.JWindow

class ScreenOverlay(
    boundsProvider: AnchorBoundsProvider
) : JWindow() {

    private val scheduler = SwingSchedulerAdapter()

    private val anchorBoundsPort = IntelliJAnchorBoundsProvider(boundsProvider)

    private val delegate = PhaseOverlayDelegate(anchorBoundsPort, scheduler)

    init {
        isAlwaysOnTop = true
        background = Color(0, 0, 0, 0)
        isFocusable = false

        delegate.afterTick = {
            delegate.resolvedFrame?.let {
                setLocation(it.drawX, it.drawY)
                setSize(it.width, it.height)
            }
        }

        delegate.onFrameResolved = { repaint() }
    }

    fun startPhase(
        phase: PhaseSpec,
        startX: Int,
        startY: Int,
        onComplete: (PhaseCompletion, Int, Int) -> Unit
    ) {
        isVisible = true
        delegate.start(phase, startX, startY, onComplete)
    }

    fun stop() {
        delegate.stop()
        dispose()
    }

    override fun paint(g: Graphics) {
        delegate.resolvedFrame?.let {
            val g2 = g as Graphics2D
            g2.drawImage(it.image, 0, 0, it.width, it.height, null)
        }
    }

    fun graphicsConfiguration(): GraphicsConfiguration =
        this.graphicsConfiguration

}
