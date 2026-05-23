package com.example.freelancing.model

import com.google.gson.annotations.SerializedName

data class Submission(
    val id: Int,
    val projectId: Int,
    val freelancerId: Int,
    val fileUrl: String?,

    @SerializedName("reference_link")
    val referenceUrl: String?,
    var status: String = "PENDING"
)