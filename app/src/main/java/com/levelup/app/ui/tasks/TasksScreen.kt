package com.levelup.app.ui.tasks

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.levelup.app.data.model.TodayTask
import com.levelup.app.ui.components.SectionHeading
import com.levelup.app.ui.components.TaskRow

@Composable
fun TasksScreen(
    tasks: List<TodayTask>,
    onTaskChecked: (String) -> Unit,
) {
    val completedCount = tasks.count { it.isComplete }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Text(
                text = "Your tasks",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "$completedCount of ${tasks.size} complete today",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp),
            )
        }
        item { SectionHeading(title = "Today's list") }
        items(tasks, key = { it.id }) { task ->
            TaskRow(
                task = task,
                onCheckedChange = { onTaskChecked(task.id) },
            )
        }
    }
}
