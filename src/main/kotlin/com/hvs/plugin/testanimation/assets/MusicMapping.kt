package com.hvs.plugin.testanimation.assets

import com.hvs.plugin.testanimation.audio.MusicId

object MusicMapping {
    fun assetFor(id: MusicId): MusicAsset =
        when (id) {
            MusicId.MESSENGER_BACKGROUND -> MusicAsset.MESSENGER_CLOUD_RUINS
        }
}