package com.hvs.plugin.testanimation.render

import com.hvs.plugin.testanimation.phase.PhaseSpec
import com.hvs.plugin.testanimation.phase.RenderTarget
import java.awt.GraphicsConfiguration
import java.awt.Image
import kotlin.math.roundToInt

object RenderSizeResolver {

    fun resolve(
        image: Image,
        spec: PhaseSpec,
        graphicsConfiguration: GraphicsConfiguration,
        dynamicScale: Double
    ): RenderSize {

        val dpiScale = graphicsConfiguration.defaultTransform.scaleX
        val pct = (spec.renderSizePercentage?.percentage ?: 100) / 100.0

        return when (spec.renderTarget) {

            RenderTarget.TOOL_WINDOW -> resolveToolWindowSize(
                image = image,
                dpiScale = dpiScale,
                basePercentage = pct,
                scale = dynamicScale
            )

            RenderTarget.SCREEN -> resolveScreenSize(
                image = image,
                graphicsConfiguration = graphicsConfiguration,
                basePercentage = pct,
                scale = dynamicScale
            )
        }
    }

    private fun resolveToolWindowSize(
        image: Image,
        dpiScale: Double,
        basePercentage: Double,
        scale: Double
    ): RenderSize {
        val baseWidth = image.getWidth(null) * basePercentage
        val baseHeight = image.getHeight(null) * basePercentage

        return RenderSize(
            width = (baseWidth * scale * dpiScale).roundToInt(),
            height = (baseHeight * scale * dpiScale).roundToInt()
        )
    }

    private fun resolveScreenSize(
        image: Image,
        graphicsConfiguration: GraphicsConfiguration,
        basePercentage: Double,
        scale: Double
    ): RenderSize {
        val dpiScale = graphicsConfiguration.defaultTransform.scaleX

        val imgW = image.getWidth(null).toDouble().coerceAtLeast(1.0)
        val imgH = image.getHeight(null).toDouble().coerceAtLeast(1.0)

        val baseW = imgW * basePercentage
        val baseH = imgH * basePercentage

        return RenderSize(
            width = (baseW * scale * dpiScale).roundToInt(),
            height = (baseH * scale * dpiScale).roundToInt()
        )
    }

}
