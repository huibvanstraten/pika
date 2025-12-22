package com.hvs.plugin.testanimation.overlay

import com.hvs.plugin.testanimation.port.ScheduledTask
import com.hvs.plugin.testanimation.port.SchedulerPort
import javax.swing.Timer

class SwingSchedulerAdapter : SchedulerPort {

    override fun scheduleEvery(periodMs: Int, task: () -> Unit): ScheduledTask {
        val timer = Timer(periodMs) { task() }.also { it.start() }

        return ScheduledTask { timer.stop() }
    }
}