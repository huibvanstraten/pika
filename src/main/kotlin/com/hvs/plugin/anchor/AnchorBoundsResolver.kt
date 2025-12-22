package com.hvs.plugin.anchor

import com.hvs.plugin.testanimation.phase.PhaseSpec
import java.awt.Rectangle

/**
 * Resolves which bounds should be used for relative positioning
 * based on the PhaseSpec anchor space.
 */
object AnchorBoundsResolver {

    fun resolve(
        spec: PhaseSpec,
        provider: AnchorBoundsProvider
    ): Rectangle =
        when (spec.anchorSpace) {

            AnchorSpace.SCREEN ->
                provider.screenBounds()

            AnchorSpace.TOOL_WINDOW ->
                provider.toolWindowBounds() ?: provider.screenBounds()

            AnchorSpace.EDITOR ->
                provider.editorBounds() ?: provider.screenBounds()
        }
}
