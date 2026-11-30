package com.levelup.app.ui.dashboard

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.levelup.app.data.model.TodayTask

class DashboardViewModel : ViewModel() {
    var tasks by mutableStateOf(sampleTasks)
        private set

    fun toggleTask(taskId: String) {
        tasks = tasks.map { task ->
            if (task.id == taskId) task.copy(isComplete = !task.isComplete) else task
        }
    }

    private companion object {
        val sampleTasks = listOf(
            TodayTask("read", "Read 10 pages", "Learning", "15 min"),
            TodayTask("move", "Take a short walk", "Wellness", "20 min"),
            TodayTask("plan", "Plan tomorrow", "Personal", "5 min"),
        )
    }
}
