package com.hvs.plugin.settings


import com.intellij.openapi.options.Configurable
import javax.swing.JComponent

class SettingsConfigurable : Configurable {

    private var component: SettingsComponent? = null
    private val state = SettingsState.getInstance()

    override fun getDisplayName(): String = "Pika Animation"

    override fun createComponent(): JComponent {
        component = SettingsComponent()
        return component!!.getPanel()
    }

    override fun isModified(): Boolean =
        component?.isModified(state) ?: false

    override fun apply() {
        component?.apply(state)
    }

    override fun reset() {
        component?.reset(state)
    }

    override fun disposeUIResources() {
        component = null
    }
}