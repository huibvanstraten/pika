package com.hvs.plugin.testanimation.overlay

import com.hvs.plugin.anchor.AnchorBoundsProvider
import com.hvs.plugin.anchor.AnchorBoundsResolver
import com.hvs.plugin.monitor.GraphicsConfigurationResolver
import com.hvs.plugin.testanimation.phase.PhaseCompletion
import com.hvs.plugin.testanimation.phase.PhaseSpec
import com.hvs.plugin.testanimation.phase.PositionRef
import com.hvs.plugin.testanimation.render.AnchorApplier
import com.hvs.plugin.testanimation.render.EasingScale
import com.hvs.plugin.testanimation.render.PixelSnapper
import com.hvs.plugin.testanimation.render.RenderMetrics
import com.hvs.plugin.testanimation.render.RenderSizeResolver
import com.hvs.plugin.testanimation.runtime.PhaseExecutor
import java.awt.Image
import java.awt.Point
import javax.swing.Timer

class PhaseOverlayDelegate(
    private val boundsProvider: AnchorBoundsProvider,
) {

    // lifecycle hooks
    var afterTick: (() -> Unit)? = null
    var onFrameResolved: (() -> Unit)? = null

    private var executor: PhaseExecutor? = null
    private var timer: Timer? = null

    // logical position (motion result)
    var logicalX = 0
        private set
    var logicalY = 0
        private set

    // final paint result
    var resolvedFrame: ResolvedFrame? = null
        private set

    // diagnostics / debug
    var renderMetrics: RenderMetrics? = null
        private set

    // ------------------------------------------------------------

    fun start(
        phase: PhaseSpec,
        startX: Int,
        startY: Int,
        onComplete: (PhaseCompletion, Int, Int) -> Unit
    ) {
        stop()

        val exec = PhaseExecutor(
            spec = phase,
            startX = startX,
            startY = startY,
            resolvePositionRef = ::resolvePositionRef,
            draw = ::onDrawFrame,
            onComplete = { completion ->
                stop()
                onComplete(completion, logicalX, logicalY)
            }
        )

        executor = exec

        timer = Timer(16) {
            exec.tick(16)
            afterTick?.invoke()
        }.also { it.start() }
    }

    fun stop() {
        timer?.stop()
        timer = null
        executor = null
        resolvedFrame = null
        renderMetrics = null
    }

    // ------------------------------------------------------------
    // Render pipeline (single source of truth)
    // ------------------------------------------------------------

    private fun onDrawFrame(
        image: Image,
        x: Int,
        y: Int,
        easedProgress: Double
    ) {
        val exec = executor ?: return
        val spec = exec.spec

        // 1️⃣ logical position
        logicalX = x
        logicalY = y

        // 2️⃣ monitor + DPI resolution
        val gc = GraphicsConfigurationResolver.forPoint(Point(x, y))
        val dpiScale = gc.defaultTransform.scaleX

        // 3️⃣ easing-based scale (zoom in/out)
        val scale = EasingScale.scaleFactor(
            spec = spec,
            easedProgress = easedProgress
        )

        // 4️⃣ base render size (handles renderSizePercentage correctly)
        val renderSize = RenderSizeResolver.resolve(
            image = image,
            spec = spec,
            graphicsConfiguration = gc,
            dynamicScale = scale
        )

        // 5️⃣ anchor adjustment
        val (anchoredX, anchoredY) = AnchorApplier.apply(
            x = logicalX,
            y = logicalY,
            anchor = spec.anchor,
            renderSize = renderSize
        )

        // 6️⃣ pixel-perfect snapping (HiDPI safe)
        val (snappedX, snappedY) = PixelSnapper.snapPointToDevicePixels(
            xUser = anchoredX.toDouble(),
            yUser = anchoredY.toDouble(),
            dpiScale = dpiScale
        )

        // 7️⃣ diagnostics
        renderMetrics = RenderMetrics(
            dpiScale = dpiScale,
            renderSize = renderSize
        )

        // 8️⃣ final resolved frame
        resolvedFrame = ResolvedFrame(
            image = image,
            drawX = snappedX,
            drawY = snappedY,
            width = renderSize.width,
            height = renderSize.height
        )

        onFrameResolved?.invoke()
    }

    // ------------------------------------------------------------
    // PositionRef resolution
    // ------------------------------------------------------------

    private fun resolvePositionRef(ref: PositionRef): Pair<Int, Int> =
        when (ref) {
            PositionRef.Current ->
                logicalX to logicalY

            is PositionRef.Absolute ->
                ref.x to ref.y

            is PositionRef.RelativeToParent -> {
                val bounds = AnchorBoundsResolver.resolve(
                    spec = executor!!.spec,
                    provider = boundsProvider
                )
                val x = bounds.x + (bounds.width * ref.xRatio).toInt()
                val y = bounds.y + (bounds.height * ref.yRatio).toInt()
                x to y
            }
        }

    // ------------------------------------------------------------
    // Debug access (intentionally limited)
    // ------------------------------------------------------------

    internal fun executorForDebug(): PhaseExecutor? = executor
}
