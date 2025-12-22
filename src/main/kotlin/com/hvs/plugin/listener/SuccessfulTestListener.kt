package com.hvs.plugin.listener

import com.hvs.plugin.testanimation.TestSuccessAnimationFactory
import com.hvs.plugin.testanimation.coordinator.AnimationCoordinator
import com.intellij.execution.testframework.sm.runner.SMTRunnerEventsListener
import com.intellij.execution.testframework.sm.runner.SMTestProxy
import com.intellij.openapi.project.Project
import com.intellij.openapi.project.ProjectManager
import com.intellij.openapi.wm.ToolWindowManager
import javax.swing.JComponent
import javax.swing.SwingUtilities

class SuccessfulTestAnimationListener : SMTRunnerEventsListener {

    override fun onTestingFinished(root: SMTestProxy.SMRootTestProxy) {
        if (!root.isPassed) return

        val project = activeProject() ?: return

        SwingUtilities.invokeLater {
            startAnimation(project)
        }
    }

    private fun startAnimation(project: Project) {
        val toolWindowParent = findRunToolWindowComponent(project) ?: return

        val orchestrator = TestSuccessAnimationFactory.create()

        val coordinator = AnimationCoordinator(
            toolWindowParent = toolWindowParent,
            orchestrator = orchestrator
        )

        coordinator.start()
    }

    private fun activeProject(): Project? =
        ProjectManager.getInstance()
            .openProjects
            .firstOrNull { it.isInitialized && !it.isDisposed }

    private fun findRunToolWindowComponent(project: Project): JComponent? {
        val runWindow = ToolWindowManager.getInstance(project)
            .getToolWindow("Run") ?: return null

        return runWindow.contentManager.selectedContent?.component
    }

    override fun onTestingStarted(testsRoot: SMTestProxy.SMRootTestProxy) = Unit
    override fun onTestsCountInSuite(count: Int) = Unit
    override fun onSuiteStarted(suite: SMTestProxy) = Unit
    override fun onSuiteFinished(suite: SMTestProxy) = Unit
    override fun onTestStarted(smTest: SMTestProxy) = Unit
    override fun onTestFinished(test: SMTestProxy) = Unit
    override fun onTestFailed(smTest: SMTestProxy) = Unit
    override fun onTestIgnored(smTest: SMTestProxy) = Unit
    override fun onSuiteTreeNodeAdded(testProxy: SMTestProxy?) = Unit
    override fun onSuiteTreeStarted(suite: SMTestProxy?) = Unit
    override fun onCustomProgressTestsCategory(categoryName: String?, testCount: Int) = Unit
    override fun onCustomProgressTestStarted() = Unit
    override fun onCustomProgressTestFailed() = Unit
    override fun onCustomProgressTestFinished() = Unit
}