package com.hvs.plugin.testanimation.audio

import com.hvs.plugin.SoundPlayer
import com.hvs.plugin.testanimation.assets.SoundMapping
import com.hvs.plugin.testanimation.port.SoundPort

class IntelliJSoundAdapter: SoundPort {
    override fun play(id: SoundId) {
        SoundPlayer.play(SoundMapping.assetFor(id))
    }
}