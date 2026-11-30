package com.levelup.app.ui.dashboard

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class DashboardViewModelTest {
    @Test
    fun togglingTaskUpdatesOnlyTheSelectedTask() {
        val viewModel = DashboardViewModel()
        val originalTasks = viewModel.tasks

        viewModel.toggleTask("read")

        assertEquals(true, viewModel.tasks.first { it.id == "read" }.isComplete)
        assertEquals(
            originalTasks.filterNot { it.id == "read" },
            viewModel.tasks.filterNot { it.id == "read" },
        )
        assertNotEquals(originalTasks, viewModel.tasks)
    }

    @Test
    fun togglingTaskAgainMarksItIncomplete() {
        val viewModel = DashboardViewModel()

        viewModel.toggleTask("read")
        viewModel.toggleTask("read")

        assertEquals(false, viewModel.tasks.first { it.id == "read" }.isComplete)
    }
}
