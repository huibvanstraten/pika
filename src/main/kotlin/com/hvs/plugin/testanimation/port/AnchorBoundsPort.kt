package com.hvs.plugin.testanimation.port

import com.hvs.plugin.anchor.AnchorSpace
import java.awt.Rectangle

/**
 * Provides anchor bounds for a phase.
 * Platform-specific (screen, tool window, etc).
 */

fun interface AnchorBoundsPort {
    fun boundsFor(anchor: AnchorSpace): Rectangle
}