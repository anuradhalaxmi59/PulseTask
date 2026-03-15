package com.example.pulsetask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // This is a Composable context
                    MainDashboard()
                }
            }
        }
    }
}

@Composable
fun MainDashboard(myViewModel: TaskViewModel = viewModel()) {
    Column {
        // First part: The Input UI
        AddTaskScreen(myViewModel)

        HorizontalDivider(thickness = 2.dp, modifier = Modifier.padding(vertical = 8.dp))

        // Second part: The List UI
        TaskListScreen(myViewModel)
    }
}

@Composable
fun AddTaskScreen(viewModel: TaskViewModel) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Add New Task", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = desc,
            onValueChange = { desc = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                viewModel.saveTask(title, desc)
                title = ""
                desc = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save to Firebase")
        }
    }
}

@Composable
fun TaskListScreen(viewModel: TaskViewModel) {
    // This line fixes the "getValue" and "tasks" errors
    val taskList by viewModel.tasks.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(taskList) { task ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = task.title, style = MaterialTheme.typography.titleLarge)
                    Text(text = task.description, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}