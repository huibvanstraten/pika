package com.hvs.plugin.testanimation.audio

import com.hvs.plugin.MusicPlayer
import com.hvs.plugin.testanimation.assets.MusicMapping
import com.hvs.plugin.testanimation.port.MusicPort

class IntelliJMusicAdapter : MusicPort {

    override fun playLoop(id: MusicId) {
        MusicPlayer.playLoop(MusicMapping.assetFor(id))
    }

    override fun stop(immediate: Boolean) {
        MusicPlayer.stop(immediate)
    }
}