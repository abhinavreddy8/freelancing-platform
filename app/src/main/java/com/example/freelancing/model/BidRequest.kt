package com.example.freelancing.model

data class BidRequest(
    val projectId: Int,
    val freelancerId: Int,
    val bidAmount: Double,
    val proposal: String = ""
)