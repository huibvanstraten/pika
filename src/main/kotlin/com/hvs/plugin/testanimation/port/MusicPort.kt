package com.hvs.plugin.testanimation.port

import com.hvs.plugin.testanimation.audio.MusicId

interface MusicPort {
    fun playLoop(id: MusicId)
    fun stop(immediate: Boolean)
}