package com.hvs.plugin.testanimation.port

fun interface SchedulerPort {
    fun scheduleEvery(periodMs: Int, task: () -> Unit): ScheduledTask
}

fun interface ScheduledTask {
    fun cancel()
}