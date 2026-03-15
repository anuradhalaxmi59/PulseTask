package com.example.pulsetask

import android.util.Log
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()

    // MutableStateFlow holds the data; StateFlow exposes it to the UI
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    init {
        fetchTasks()
    }

    private fun fetchTasks() {
        // .orderBy allows you to see newest tasks at the bottom
        db.collection("Tasks")
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    Log.w("Firebase", "Listen failed.", e)
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    // This converts Firebase documents directly into our Task Kotlin objects
                    val taskList = snapshot.toObjects(Task::class.java)
                    _tasks.value = taskList
                }
            }
    }

    fun saveTask(title: String, description: String) {
        if (title.isBlank()) return

        val task = Task(title = title, description = description)
        db.collection("Tasks")
            .add(task)
            .addOnSuccessListener { Log.d("Firebase", "Task Saved!") }
            .addOnFailureListener { Log.e("Firebase", "Save Failed", it) }
    }
}