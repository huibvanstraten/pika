package com.hvs.plugin.anchor

import java.awt.Rectangle

/**
 * Provides screen-space bounds for different anchor spaces.
 * Implementations are platform-specific (e.g. IntelliJ).
 */
interface AnchorBoundsProvider {

    /**
     * Full screen bounds (physical monitor).
     */
    fun screenBounds(): Rectangle

    /**
     * ToolWindow bounds in screen coordinates, or null if unavailable.
     */
    fun toolWindowBounds(): Rectangle?

    /**
     * Editor bounds in screen coordinates, or null if unavailable.
     */
    fun editorBounds(): Rectangle?
}
