package com.hvs.plugin


import com.hvs.plugin.settings.SettingsState
import com.hvs.plugin.testanimation.assets.SoundAsset
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.Clip

object MusicPlayer {

    private var clip: Clip? = null
    private var currentAsset: SoundAsset? = null

    @Synchronized
    fun playLoop(asset: SoundAsset) {
        if (!SettingsState.getInstance().soundEnabled) return

        // already playing this track
        if (clip?.isRunning == true && currentAsset == asset) return

        stop()

        val pathToClip = requireNotNull(
            MusicPlayer::class.java.getResource(asset.resourcePath)
        ) {
            "Missing music: ${asset.resourcePath}"
        }

        clip = AudioSystem.getClip().apply {
            open(AudioSystem.getAudioInputStream(pathToClip))
            loop(Clip.LOOP_CONTINUOUSLY)
            start()
        }

        currentAsset = asset
    }

    @Synchronized
    fun stop() {
        clip?.let {
            if (it.isRunning) it.stop()
            it.flush()
            it.close()
        }
        clip = null
        currentAsset = null
    }
}
