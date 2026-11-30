package com.levelup.app.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.levelup.app.data.model.TodayTask
import com.levelup.app.ui.components.PlayerSummaryCard
import com.levelup.app.ui.components.SectionHeading
import com.levelup.app.ui.components.TaskRow

@Composable
fun DashboardScreen(
    tasks: List<TodayTask>,
    onTaskChecked: (String) -> Unit,
    onOpenTasks: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            Text(
                text = "Good to see you, Alex",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "A little progress adds up.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp),
            )
        }
        item { PlayerSummaryCard() }
        item {
            SectionHeading(
                title = "Today's tasks",
                action = {
                    TextButton(onClick = onOpenTasks) {
                        Text("See all")
                    }
                },
            )
        }
        items(tasks, key = { it.id }) { task ->
            TaskRow(
                task = task,
                onCheckedChange = { onTaskChecked(task.id) },
            )
        }
    }
}
