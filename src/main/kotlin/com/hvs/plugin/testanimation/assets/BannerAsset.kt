package com.hvs.plugin.testanimation.assets

import java.awt.Image
import javax.imageio.ImageIO

object BannerAssets {

    val TESTS_PASSED: Image =
        ImageIO.read(
            requireNotNull(
                BannerAssets::class.java.getResource(
                    "/images/messenger/messages/tests_passed.png"
                )
            ) { "Missing Tests Passed banner image" }
        )
}
