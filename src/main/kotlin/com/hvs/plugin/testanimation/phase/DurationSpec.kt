package com.hvs.plugin.testanimation.phase

sealed class DurationSpec {

    data class Distance(val pixels: Int) : DurationSpec()
    data class Frames(val loops: Int) : DurationSpec()
    data class Time(val millis: Int) : DurationSpec()
    object Infinite : DurationSpec()
}
