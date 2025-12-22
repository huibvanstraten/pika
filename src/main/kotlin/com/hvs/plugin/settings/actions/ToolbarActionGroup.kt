package com.hvs.plugin.settings.actions

import com.intellij.openapi.actionSystem.ActionGroup
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent

class ToolbarActionGroup : ActionGroup() {

    private val toggleEnabledAction = ToggleEnabledAction()
    private val toggleSoundAction = ToggleSoundAction()
    private val menuAction = MenuAction()

    override fun getChildren(e: AnActionEvent?): Array<AnAction> =
        arrayOf(
            toggleEnabledAction,
            toggleSoundAction,
            menuAction,
            )

}
