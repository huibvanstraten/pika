package com.hvs.plugin.testanimation.overlay

import com.hvs.plugin.monitor.GraphicsConfigurationResolver
import java.awt.AlphaComposite
import java.awt.Color
import java.awt.Graphics
import java.awt.Graphics2D
import java.awt.Image
import java.awt.MouseInfo
import javax.swing.JWindow
import javax.swing.Timer
import kotlin.math.roundToInt

class ScreenBannerOverlay(
    private val image: Image
) : JWindow() {

    private var alpha = 0f
    private var timer: Timer? = null

    init {
        isAlwaysOnTop = true
        background = Color(0, 0, 0, 0)
        isFocusable = false
    }

    fun showCentered(durationMs: Int = 1500) {
        val imageWidth = image.getWidth(null)
        val imageHeight = image.getHeight(null)

        val gc = GraphicsConfigurationResolver.forPoint(
            MouseInfo.getPointerInfo().location
        )

        val bounds = gc.bounds

        setSize(imageWidth, imageHeight)
        setLocation(
            bounds.x + (bounds.width - imageWidth) / 2,
            bounds.y + (bounds.height * 0.25).roundToInt()
        )

        isVisible = true


        fade(0f, 1f) {
            Timer(durationMs) {
                fade(1f, 0f) { dispose() }
            }.apply { isRepeats = false }.start()
        }
    }

    override fun paint(g: Graphics) {
        val g2 = g as Graphics2D
        g2.composite = AlphaComposite.getInstance(
            AlphaComposite.SRC_OVER,
            alpha
        )
        g2.drawImage(image, 0, 0, null)
    }

    private fun fade(from: Float, to: Float, onDone: () -> Unit) {
        timer?.stop()
        alpha = from

        val steps = 15
        val delta = (to - from) / steps
        var count = 0

        timer = Timer(30) {
            alpha += delta
            repaint()
            if (++count >= steps) {
                timer?.stop()
                alpha = to
                repaint()
                onDone()
            }
        }.also { it.start() }
    }
}
