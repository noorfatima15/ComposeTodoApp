package com.example.composetodoapp

import java.util.Date

data class Todo(
    val id: Int,
    val title: String,
    val createdAt: Date,
)

