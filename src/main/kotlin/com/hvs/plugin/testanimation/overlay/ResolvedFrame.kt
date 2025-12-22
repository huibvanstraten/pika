package com.hvs.plugin.testanimation.overlay


import java.awt.Image

data class ResolvedFrame(
    val image: Image,
    val drawX: Int,
    val drawY: Int,
    val width: Int,
    val height: Int
)
