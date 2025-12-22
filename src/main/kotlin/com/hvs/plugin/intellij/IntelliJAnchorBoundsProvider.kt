package com.hvs.plugin.intellij

import com.hvs.plugin.anchor.AnchorBoundsProvider
import com.hvs.plugin.monitor.GraphicsConfigurationResolver

import com.intellij.openapi.editor.Editor
import com.intellij.openapi.wm.ToolWindow
import java.awt.Point
import java.awt.Rectangle
import javax.swing.JComponent
import javax.swing.SwingUtilities

object IntelliJAnchorBoundsProviders {

    fun forToolWindow(toolWindow: ToolWindow): AnchorBoundsProvider =
        ToolWindowBoundsProvider(toolWindow)

    fun forEditor(editor: Editor): AnchorBoundsProvider =
        EditorBoundsProvider(editor)

    fun forComponent(component: JComponent): AnchorBoundsProvider =
        object : AnchorBoundsProvider {

            override fun screenBounds(): Rectangle =
                GraphicsConfigurationResolver
                    .forPoint(component.locationOnScreen)
                    .bounds

            override fun toolWindowBounds(): Rectangle? {
                if (!component.isShowing) return null

                val p = SwingUtilities.convertPoint(component, 0, 0, null)
                return Rectangle(p.x, p.y, component.width, component.height)
            }

            override fun editorBounds(): Rectangle? = null
        }

    fun forScreen(
        referencePointOnScreen: () -> Point
    ): AnchorBoundsProvider =
        object : AnchorBoundsProvider {

            override fun screenBounds(): Rectangle =
                GraphicsConfigurationResolver
                    .forPoint(referencePointOnScreen())
                    .bounds

            override fun toolWindowBounds(): Rectangle? = null
            override fun editorBounds(): Rectangle? = null
        }
}


