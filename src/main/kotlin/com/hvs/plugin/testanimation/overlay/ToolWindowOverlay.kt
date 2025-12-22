package com.hvs.plugin.testanimation.overlay

import com.hvs.plugin.anchor.AnchorBoundsProvider
import com.hvs.plugin.anchor.IntelliJAnchorBoundsProvider
import com.hvs.plugin.testanimation.phase.PhaseCompletion
import com.hvs.plugin.testanimation.phase.PhaseSpec
import com.hvs.plugin.testanimation.runtime.PhaseExecutor
import java.awt.Graphics
import java.awt.Graphics2D
import javax.swing.JComponent

class ToolWindowOverlay(
    boundsProvider: AnchorBoundsProvider,
) : JComponent() {

    private val scheduler = SwingSchedulerAdapter()
    private val anchorBoundsPort = IntelliJAnchorBoundsProvider(boundsProvider)

    private val delegate = PhaseOverlayDelegate(anchorBoundsPort, scheduler)

    internal fun executorForDebug(): PhaseExecutor? =
        delegate.executorForDebug()

    init {
        isOpaque = false

        delegate.onFrameResolved = { repaint() }
    }

    fun startPhase(
        phase: PhaseSpec,
        startX: Int,
        startY: Int,
        onComplete: (PhaseCompletion, Int, Int) -> Unit
    ) {
        delegate.start(phase, startX, startY, onComplete)
    }

    fun stop() = delegate.stop()

    override fun paintComponent(g: Graphics) {
        delegate.resolvedFrame?.let {
            val g2 = g as Graphics2D
            g2.drawImage(it.image, it.drawX, it.drawY, it.width, it.height, null)
        }
    }
}
