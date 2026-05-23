package com.example.freelancing.model

import com.google.gson.annotations.SerializedName

data class Bid(
    val id: Int,
    val projectId: Int,
    val freelancerId: Int,
    val bidAmount: Double,
    val proposal: String?,
    val status: String
)