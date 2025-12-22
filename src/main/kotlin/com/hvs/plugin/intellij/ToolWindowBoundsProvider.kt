package com.hvs.plugin.intellij

import com.hvs.plugin.anchor.AnchorBoundsProvider
import com.intellij.openapi.wm.ToolWindow
import java.awt.Rectangle
import javax.swing.SwingUtilities

class ToolWindowBoundsProvider(
    private val toolWindow: ToolWindow
) : AnchorBoundsProvider {

    override fun screenBounds(): Rectangle =
        toolWindow.component.graphicsConfiguration.bounds

    override fun toolWindowBounds(): Rectangle? {
        val component = toolWindow.component
        if (!component.isShowing) return null

        val locationOnScreen = SwingUtilities.convertPoint(
            component,
            0,
            0,
            null
        )

        return Rectangle(
            locationOnScreen.x,
            locationOnScreen.y,
            component.width,
            component.height
        )
    }

    override fun editorBounds(): Rectangle? = null
}
