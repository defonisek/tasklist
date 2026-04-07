package com.example.tasklist

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(viewModel: TaskViewModel) {
    val tasks by viewModel.tasks.collectAsState()

    var newTitle by rememberSaveable { mutableStateOf("") }
    var editingItem by remember { mutableStateOf<TaskItem?>(null) }
    var editTitle by rememberSaveable { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Список") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = newTitle,
                    onValueChange = { newTitle = it },
                    modifier = Modifier.weight(1f),
                    label = { Text("Новый элемент") },
                    singleLine = true
                )
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = {
                        viewModel.addTask(newTitle)
                        newTitle = ""
                    }
                ) {
                    Text("Добавить")
                }
            }

            Spacer(Modifier.height(16.dp))

            if (tasks.isEmpty()) {
                Text(
                    text = "Список пуст",
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(
                        items = tasks,
                        key = { it.id }
                    ) { item ->
                        TaskRow(
                            item = item,
                            onChecked = { checked ->
                                viewModel.setDone(item, checked)
                            },
                            onEdit = {
                                editingItem = item
                                editTitle = item.title
                            },
                            onDelete = {
                                viewModel.deleteTask(item)
                            }
                        )
                    }
                }
            }
        }
    }

    if (editingItem != null) {
        AlertDialog(
            onDismissRequest = { },
            title = { Text("Редактировать элемент") },
            text = {
                OutlinedTextField(
                    value = editTitle,
                    onValueChange = { editTitle = it },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        editingItem?.let { item ->
                            viewModel.renameTask(item, editTitle)
                        }
                        editingItem = null
                    }
                ) {
                    Text("Сохранить")
                }
            },
            dismissButton = {
                TextButton(onClick = { }) {
                    Text("Отмена")
                }
            }
        )
    }
}

@Composable
private fun TaskRow(
    item: TaskItem,
    onChecked: (Boolean) -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val textDecoration =
        if (item.isDone) TextDecoration.LineThrough else TextDecoration.None

    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = item.isDone,
                onCheckedChange = onChecked
            )

            Text(
                text = item.title,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
                style = MaterialTheme.typography.bodyLarge.copy(
                    textDecoration = textDecoration
                ),
                color = if (item.isDone) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            )

            TextButton(onClick = onEdit) {
                Text("Изм.")
            }

            TextButton(onClick = onDelete) {
                Text("Удал.")
            }
        }
    }
}