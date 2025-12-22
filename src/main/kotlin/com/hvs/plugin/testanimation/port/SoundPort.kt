package com.hvs.plugin.testanimation.port

import com.hvs.plugin.testanimation.audio.SoundId

fun interface SoundPort {
    fun play(id: SoundId)
}