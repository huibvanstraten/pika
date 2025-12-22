package com.hvs.plugin.testanimation.assets

import com.hvs.plugin.testanimation.audio.SoundId

object SoundMapping {

    fun assetFor(id: SoundId): SoundAsset =
        when (id) {
            SoundId.RUN -> SoundAsset.RUN
            SoundId.VICTORY -> SoundAsset.THUNDER
            SoundId.VICTORY_END -> SoundAsset.SHINE
            SoundId.JUMP -> SoundAsset.JUMP
            SoundId.FLOAT -> SoundAsset.TORNADO
        }
}