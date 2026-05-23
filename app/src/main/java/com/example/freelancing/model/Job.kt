package com.example.freelancing.model


data class Job(
    val id: Int,
    val clientId: Int,
    val title: String,
    val description: String,
    val budget: Double,
    val deadline: String,
    val skills: List<String>,
    val status: String
)