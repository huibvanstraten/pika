package com.hvs.plugin

import com.hvs.plugin.settings.SettingsState
import com.hvs.plugin.testanimation.assets.SoundAsset
import java.util.concurrent.ConcurrentHashMap
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.Clip

object SoundPlayer {

    private val clips = ConcurrentHashMap<SoundAsset, Clip>()

    fun play(asset: SoundAsset) {
        if (!SettingsState.getInstance().soundEnabled) return

        val clip = clips.getOrPut(asset) {
            val pathToClip = requireNotNull(
                SoundPlayer::class.java.getResource(asset.resourcePath)
            ) {
                "Missing sound: ${asset.resourcePath}"
            }

            AudioSystem.getClip().apply {
                open(AudioSystem.getAudioInputStream(pathToClip))
            }
        }

        if (clip.isRunning) {
            clip.stop()
        }

        clip.framePosition = 0
        clip.start()
    }
}