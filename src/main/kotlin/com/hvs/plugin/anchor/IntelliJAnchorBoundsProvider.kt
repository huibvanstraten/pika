package com.hvs.plugin.anchor

import com.hvs.plugin.testanimation.port.AnchorBoundsPort
import java.awt.Rectangle

class IntelliJAnchorBoundsProvider(
    private val provider: AnchorBoundsProvider
    ) : AnchorBoundsPort
    {

        override fun boundsFor(anchor: AnchorSpace): Rectangle =
            when (anchor) {
                AnchorSpace.SCREEN->
                    provider.screenBounds()

                AnchorSpace.TOOL_WINDOW ->
                    provider.toolWindowBounds()
                        ?: provider.screenBounds()

                AnchorSpace.EDITOR ->
                    provider.editorBounds()
                        ?: provider.screenBounds()
            }
    }