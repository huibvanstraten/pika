package com.hvs.plugin.testanimation.assets

import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

enum class MusicAsset(
    val resourcePath: String,
    val fadeOut: Duration? = null,
) {
    MESSENGER_CLOUD_RUINS(
        resourcePath = "/sounds/music/cloud_ruins.wav",
        fadeOut = 1200.milliseconds,
    )
}