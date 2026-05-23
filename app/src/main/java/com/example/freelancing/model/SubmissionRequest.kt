package com.example.freelancing.model

data class SubmissionRequest(
    val projectId: Int,
    val freelancerId: Int,
    val fileUrl: String,
    val referenceLink: String
)