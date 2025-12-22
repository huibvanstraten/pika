package com.hvs.plugin.settings.actions


import com.hvs.plugin.settings.SettingsState
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.ToggleAction

class ToggleEnabledAction : ToggleAction(
    "Enable",
    "Enable or disable plugin",
    Icons.ENABLE_PLUGIN
) {

    override fun isSelected(e: AnActionEvent): Boolean =
        SettingsState.getInstance().enabled

    override fun setSelected(e: AnActionEvent, state: Boolean) {
        SettingsState.getInstance().enabled = state
    }

    override fun update(e: AnActionEvent) {
        super.update(e)
        e.presentation.icon =
            if (SettingsState.getInstance().enabled)
                Icons.ENABLE_PLUGIN
            else
                Icons.DISABLE_PLUGIN
    }
}
