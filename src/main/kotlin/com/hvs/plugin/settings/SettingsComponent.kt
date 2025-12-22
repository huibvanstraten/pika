package com.hvs.plugin.settings


import javax.swing.BoxLayout
import javax.swing.JCheckBox
import javax.swing.JComponent
import javax.swing.JPanel

class SettingsComponent {

    private val enableAnimationCheckbox = JCheckBox("Enable animation")
    private val enableSoundCheckbox = JCheckBox("Enable sound effects")

    private val panel = JPanel().apply {
        layout = BoxLayout(this, BoxLayout.Y_AXIS)
        add(enableAnimationCheckbox)
        add(enableSoundCheckbox)
    }

    fun getPanel(): JComponent = panel

    fun isModified(state: SettingsState): Boolean =
        enableAnimationCheckbox.isSelected != state.enabled ||
            enableSoundCheckbox.isSelected != state.soundEnabled

    fun apply(state: SettingsState) {
        state.enabled = enableAnimationCheckbox.isSelected
        state.soundEnabled = enableSoundCheckbox.isSelected
    }

    fun reset(state: SettingsState) {
        enableAnimationCheckbox.isSelected = state.enabled
        enableSoundCheckbox.isSelected = state.soundEnabled
    }
}
