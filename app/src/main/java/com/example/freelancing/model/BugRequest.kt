package com.example.freelancing.model

data class BugRequest(
    val projectId: Int,
    val freelancerId: Int,
    val title: String,
    val description: String
)