package com.example.freelancing.model

data class Bug(
    val id: Int,
    val projectId: Int,
    val freelancerId: Int,
    val title: String,
    val description: String,
    val status: String
)