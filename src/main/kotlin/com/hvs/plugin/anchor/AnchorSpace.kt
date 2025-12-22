package com.hvs.plugin.anchor

/**
 * Defines the coordinate space used when resolving relative positions.
 */
enum class AnchorSpace {
    /**
     * Entire physical screen (monitor).
     */
    SCREEN,

    /**
     * IntelliJ ToolWindow bounds.
     */
    TOOL_WINDOW,

    /**
     * IntelliJ editor bounds.
     */
    EDITOR
}
