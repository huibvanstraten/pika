package com.hvs.plugin


import com.hvs.plugin.settings.SettingsState
import com.hvs.plugin.testanimation.assets.MusicAsset
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.Clip
import javax.sound.sampled.FloatControl
import javax.swing.Timer
import kotlin.time.Duration

object MusicPlayer {

    private var clip: Clip? = null
    private var currentAsset: MusicAsset? = null
    private var fadeThread: Thread? = null

    @Synchronized
    fun playLoop(asset: MusicAsset) {
        if (!SettingsState.getInstance().soundEnabled) return

        if (clip?.isRunning == true && currentAsset == asset) return

        stop(immediate = true)

        val url = requireNotNull(
            MusicPlayer::class.java.getResource(asset.resourcePath)
        )

        clip = AudioSystem.getClip().apply {
            open(AudioSystem.getAudioInputStream(url))
            loop(Clip.LOOP_CONTINUOUSLY)
            start()
        }

        currentAsset = asset
    }

    @Synchronized
    fun stop(immediate: Boolean) {
        val localClip = clip ?: return
        val asset = currentAsset

        fadeThread?.interrupt()
        fadeThread = null

        if (!immediate && asset?.fadeOut != null) {
            fadeThread = Thread {
                fadeOutAndStop(localClip, asset.fadeOut)
            }.also { it.start() }
        } else {
            localClip.stop()
            localClip.close()
            clip = null
            currentAsset = null
        }
    }

    private fun fadeOutAndStop(
        clip: Clip,
        duration: Duration
    ) {
        val control =
            clip.getControl(FloatControl.Type.MASTER_GAIN) as? FloatControl
                ?: run {
                    clip.stop()
                    clip.close()
                    return
                }

        val fps = 60
        val steps = (duration.inWholeMilliseconds / (1000 / fps)).toInt().coerceAtLeast(1)
        val start = control.value
        val end = control.minimum

        var step = 0
        Timer((1000 / fps)) {
            step++
            val progress = step.toDouble() / steps

            val eased = 1.0 - kotlin.math.ln(1 + progress * 9) / kotlin.math.ln(10.0)

            control.value = (start + (end - start) * eased).toFloat()

            if (step >= steps) {
                (it.source as Timer).stop()
                clip.stop()
                clip.close()
                synchronized(this) {
                    if (this.clip == clip) {
                        this.clip = null
                        currentAsset = null
                    }
                }
            }
        }.apply { start() }
    }
}
