package com.hvs.plugin.settings.actions


import com.hvs.plugin.settings.SettingsState
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.ToggleAction

class ToggleSoundAction : ToggleAction(
    "Sound",
    "Enable or disable sound effects",
    Icons.SOUND_ON
) {

    override fun isSelected(e: AnActionEvent): Boolean =
        SettingsState.getInstance().soundEnabled

    override fun setSelected(e: AnActionEvent, state: Boolean) {
        SettingsState.getInstance().soundEnabled = state
    }

    override fun update(e: AnActionEvent) {
        super.update(e)
        e.presentation.icon =
            if (SettingsState.getInstance().soundEnabled)
                Icons.SOUND_ON
            else
                Icons.SOUND_OFF
    }
}
