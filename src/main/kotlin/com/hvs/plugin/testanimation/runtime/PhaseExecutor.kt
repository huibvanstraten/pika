package com.hvs.plugin.testanimation.runtime


import com.hvs.plugin.testanimation.audio.IntelliJSoundAdapter
import com.hvs.plugin.testanimation.phase.DurationSpec
import com.hvs.plugin.testanimation.phase.PhaseCompletion
import com.hvs.plugin.testanimation.phase.PhaseSpec
import com.hvs.plugin.testanimation.phase.PositionRef
import com.hvs.plugin.testanimation.port.SoundPort
import com.hvs.plugin.testanimation.runtime.engines.EasingEngine
import com.hvs.plugin.testanimation.runtime.engines.MotionEngine
import java.awt.Image
import kotlin.math.max
import kotlin.math.min

class PhaseExecutor(
    val spec: PhaseSpec,
    private val startX: Int,
    private val startY: Int,
    private val resolvePositionRef: (PositionRef) -> Pair<Int, Int>,
    private val draw: (Image, Int, Int, Double) -> Unit,
    private val onComplete: (PhaseCompletion) -> Unit
) {

    private val soundPort: SoundPort = IntelliJSoundAdapter()

    init {
        spec.onStartSound?.let { soundPort.play(it) }
    }

    // ---- runtime state  ----
    private var elapsedMs: Int = 0
    private var currentFrameIndex: Int = 0
    private var completedLoops: Int = 0
    private var frameElapsedMs: Int = 0
    private var completed: Boolean = false

    /**
     * Called by the coordinator (e.g. every 16ms)
     */
    fun tick(deltaMs: Int) {
        if (completed) return

        elapsedMs += deltaMs

        val progress = computeProgress()
        val eased: Float = EasingEngine.apply(progress, spec.easing)

        // motion
        val (x, y) = MotionEngine.resolvePosition(
            motion = spec.motion,
            startX = startX,
            startY = startY,
            elapsedMs = elapsedMs,
            easedProgress = eased,
            resolvePositionRef = resolvePositionRef
        )

        // frames
        frameElapsedMs += deltaMs
        if (frameElapsedMs >= spec.frameRate.msPerFrame) {
            frameElapsedMs -= spec.frameRate.msPerFrame
            advanceFrame()
        }

        // draw
        draw(currentFrame(), x, y, eased.toDouble())

        // completion
        if (isComplete(progress)) {
            completed = true
            spec.onEndSound?.let { soundPort.play(it) }
            onComplete(spec.onComplete)
        }
    }

    // ---------------------------------------------------------------------

    private fun computeProgress(): Float =
        when (val d = spec.duration) {

            is DurationSpec.Time -> {
                val raw = elapsedMs.toFloat() / d.millis.toFloat()
                clamp01(raw)
            }

            is DurationSpec.Distance -> {
                val raw = elapsedMs.toFloat() / estimateDurationMs(d).toFloat()
                clamp01(raw)
            }

            is DurationSpec.Frames -> {
                val loops = max(1, d.loops)
                val raw = completedLoops.toFloat() / loops.toFloat()
                clamp01(raw)
            }

            DurationSpec.Infinite -> 0f
        }

    private fun clamp01(v: Float): Float = min(1f, max(0f, v))

    private fun isComplete(progress: Float): Boolean =
        when (spec.duration) {
            DurationSpec.Infinite -> false
            else -> progress >= 1f
        }

    // ---------------------------------------------------------------------

    private fun advanceFrame() {
        val frames = spec.frames
        val prev = currentFrameIndex

        currentFrameIndex = (prev + 1) % frames.size

        if (prev == frames.lastIndex && currentFrameIndex == 0) {
            completedLoops++
        }
    }

    private fun currentFrame(): Image =
        spec.frames[currentFrameIndex]

    // ---------------------------------------------------------------------

    /**
     * Distance → time heuristic.
     * You can refine this later without touching animation code.
     */
    private fun estimateDurationMs(distance: DurationSpec.Distance): Int =
        distance.pixels * 4

    internal fun startXForDebug(): Int = startX
    internal fun startYForDebug(): Int = startY
}





