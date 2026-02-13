package com.example.taskmanager.ui.tasks

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskmanager.models.Task
import com.example.taskmanager.ui.theme.TaskManagerTheme

@Composable
fun TaskViewCell(
    modifier: Modifier = Modifier,
    task: Task,
    onClick: () -> Unit = {},
    onCheck: (Boolean) -> Unit = {}
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier         // <- CORREÇÃO IMPORTANTE
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = task.name ?: "",
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                fontSize = 24.sp
            )

            Text(
                text = task.qtd?.toString() ?: "",
                modifier = Modifier.padding(16.dp),
                fontSize = 24.sp
            )

            Checkbox(
                checked = task.checked ?: false,
                onCheckedChange = { onCheck(it) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskViewCellPreview() {
    TaskManagerTheme {
        TaskViewCell(
            task = Task(
                name = "Example task",
                qtd = 2.0,
                checked = false
            )
        )
    }
}
