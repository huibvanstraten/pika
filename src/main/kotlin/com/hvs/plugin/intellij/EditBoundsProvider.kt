package com.hvs.plugin.intellij


import com.hvs.plugin.anchor.AnchorBoundsProvider
import com.intellij.openapi.editor.Editor
import java.awt.Rectangle
import javax.swing.SwingUtilities

class EditorBoundsProvider(
    private val editor: Editor
) : AnchorBoundsProvider {

    override fun screenBounds(): Rectangle =
        editor.component.graphicsConfiguration.bounds

    override fun toolWindowBounds(): Rectangle? = null

    override fun editorBounds(): Rectangle? {
        val component = editor.component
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
}
