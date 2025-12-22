package com.hvs.plugin.settings.actions


import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.options.ShowSettingsUtil

class MenuAction : AnAction(
    "Settings",
    "Open animation settings",
    Icons.MENU
) {

    override fun actionPerformed(e: AnActionEvent) {
        ShowSettingsUtil.getInstance()
            .showSettingsDialog(e.project, "Animation")
    }
}