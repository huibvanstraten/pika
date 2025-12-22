package com.hvs.plugin.monitor

import java.awt.GraphicsConfiguration
import java.awt.GraphicsEnvironment
import java.awt.Point
import java.awt.Rectangle

object GraphicsConfigurationResolver {

    fun forPoint(pointOnScreen: Point): GraphicsConfiguration {
        val env = GraphicsEnvironment.getLocalGraphicsEnvironment()
        val devices = env.screenDevices

        // Prefer the device whose bounds contain the point
        devices.forEach { device ->
            device.configurations.forEach { cfg ->
                if (cfg.bounds.contains(pointOnScreen)) return cfg
            }
        }

        // Fallback: closest device by distance to bounds center
        fun Rectangle.center() = Point(x + width / 2, y + height / 2)

        return devices
            .flatMap { it.configurations.asList() }
            .minBy { cfg ->
                val c = cfg.bounds.center()
                val dx = c.x - pointOnScreen.x
                val dy = c.y - pointOnScreen.y
                dx * dx + dy * dy
            }
    }
}
