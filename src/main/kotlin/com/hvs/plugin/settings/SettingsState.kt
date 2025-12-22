package com.hvs.plugin.settings


import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.Service
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.components.service


@Service(Service.Level.APP)
@State(
    name = "PluginSettings",
    storages = [Storage("plugin.xml")]
)
class SettingsState : PersistentStateComponent<SettingsState> {

    var enabled: Boolean = true
    var soundEnabled: Boolean = true

    override fun getState(): SettingsState = this

    override fun loadState(state: SettingsState) {
        this.enabled = state.enabled
        this.soundEnabled = state.soundEnabled
    }

    companion object {
        fun getInstance(): SettingsState =
            service()
    }
}