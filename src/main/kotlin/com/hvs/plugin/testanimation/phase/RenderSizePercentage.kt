package com.hvs.plugin.testanimation.phase

@JvmInline
value class RenderSizePercentage(val percentage: Int) {
    init {
        require(percentage in 20..300) { "Percentage must be between 20 and 300" }
    }
}