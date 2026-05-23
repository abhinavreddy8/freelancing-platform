package com.example.freelancing.model
data class Contract(
    val title: String,
    val bidAmount: String,
    var status: String = "In Progress",
    var fileUrl: String = "",
    var referenceUrl: String = ""
)