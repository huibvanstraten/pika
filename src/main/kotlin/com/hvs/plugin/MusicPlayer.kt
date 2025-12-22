package com.hvs.plugin

import com.hvs.plugin.settings.SettingsState
import com.hvs.plugin.testanimation.assets.MusicAsset
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.Clip
import javax.sound.sampled.FloatControl
import javax.swing.Timer
import kotlin.time.Duration

object MusicPlayer {

    private enum class State {
        STOPPED,
        PLAYING,
        FADING_OUT
    }

    private var state = State.STOPPED
    private var clip: Clip? = null
    private var currentAsset: MusicAsset? = null
    private var fadeTimer: Timer? = null

    @Synchronized
    fun playLoop(asset: MusicAsset) {
        if (!SettingsState.getInstance().soundEnabled) return

        // 🔒 Never interrupt a fade
        if (state == State.FADING_OUT) {
            return
        }

        // Already playing same track
        if (state == State.PLAYING && currentAsset == asset) {
            return
        }

        stopInternal()

        val url = requireNotNull(
            MusicPlayer::class.java.getResource(asset.resourcePath)
        )

        clip = AudioSystem.getClip().apply {
            open(AudioSystem.getAudioInputStream(url))
            loop(Clip.LOOP_CONTINUOUSLY)
            start()
        }

        currentAsset = asset
        state = State.PLAYING
    }

    @Synchronized
    fun stop(immediate: Boolean) {
        when (state) {
            State.STOPPED -> return

            State.FADING_OUT -> {
                // 🔒 Fade is terminal
                return
            }

            State.PLAYING -> {
                val asset = currentAsset ?: return

                if (!immediate && asset.fadeOut != null) {
                    state = State.FADING_OUT
                    fadeOutAndStop(asset.fadeOut)
                } else {
                    stopInternal()
                }
            }
        }
    }

    private fun stopInternal() {
        fadeTimer?.stop()
        fadeTimer = null

        clip?.stop()
        clip?.close()

        clip = null
        currentAsset = null
        state = State.STOPPED
    }

    private fun fadeOutAndStop(duration: Duration) {
        val localClip = clip ?: return

        val control =
            localClip.getControl(FloatControl.Type.MASTER_GAIN) as? FloatControl

        if (control == null) {
            // No volume control → timed stop
            fadeTimer = Timer(duration.inWholeMilliseconds.toInt()) {
                stopInternal()
            }.apply { isRepeats = false }.also { it.start() }
            return
        }

        val fps = 60
        val intervalMs = 1000 / fps
        val steps =
            (duration.inWholeMilliseconds / intervalMs).coerceAtLeast(1)

        val startDb = control.value
        val endDb = maxOf(control.minimum, -58f)

        var step = 0

        fadeTimer = Timer(intervalMs) {
            step++
            val t = step.toFloat() / steps.toFloat()
            control.value = startDb + (endDb - startDb) * t

            if (step >= steps) {
                fadeTimer?.stop()
                fadeTimer = null

                // settle before stopping → no click
                Timer(40) {
                    stopInternal()
                }.apply { isRepeats = false }.start()
            }
        }.also { it.start() }
    }
}
