package com.hvs.plugin.testanimation.overlay

import com.hvs.plugin.testanimation.overlay.debug.PhaseDebugAdapter
import com.hvs.plugin.testanimation.phase.MotionSpec
import com.intellij.ui.JBColor
import java.awt.Graphics
import java.awt.Graphics2D
import javax.swing.JComponent

class DebugOverlay(
    private val debugAdapter: PhaseDebugAdapter
) : JComponent() {

    init {
        isOpaque = false
    }

    override fun paintComponent(g: Graphics) {
        val snapshot = debugAdapter.snapshot() ?: return
        val g2 = g as Graphics2D

        // Anchor point
        g2.color = JBColor.RED
        g2.fillOval(snapshot.startX - 3, snapshot.startY - 3, 6, 6)

        // Velocity vector
        val motion = snapshot.motion
        if (motion is MotionSpec.Velocity) {
            g2.color = JBColor.GREEN
            g2.drawLine(
                snapshot.startX,
                snapshot.startY,
                snapshot.startX + motion.vx * 5,
                snapshot.startY + motion.vy * 5
            )
        }
    }
}
