package com.hvs.plugin.testanimation.assets

enum class AnimationAsset(
    val basePath: String,
    val frameCount: Int
) {
    RUN("/images/messenger/run", 4),
    IDLE("/images/messenger/idle", 1),
    VICTORY("/images/messenger/victory", 6),
    JUMP("/images/messenger/jump", 4),
    FLOAT("/images/messenger/float", 4),
}
