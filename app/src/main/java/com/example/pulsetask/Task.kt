package com.example.pulsetask

data class Task(
    val title: String = "",
    val description: String = "",
    val timestamp: Long = System.currentTimeMillis()
)