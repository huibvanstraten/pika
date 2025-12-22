package com.hvs.plugin.testanimation.assets

import java.awt.Image
import javax.imageio.ImageIO

object FrameLoader {

    private val cache = mutableMapOf<AnimationAsset, List<Image>>()

    fun load(frames: AnimationAsset): List<Image> =
        cache.getOrPut(frames) {
            (0 until frames.frameCount).map { index ->
                val path = "${frames.basePath}/frame_$index.png"
                println("Loading $path")
                ImageIO.read(
                    requireNotNull(FrameLoader::class.java.getResource(path))
                )
            }
        }

}
