package com.example.freelancing.model

import com.google.gson.annotations.SerializedName

data class Review(

    val id: Int? = null,

    @SerializedName("projectId")
    val projectId: Int,

    @SerializedName("reviewerId")
    val reviewerId: Int,

    @SerializedName("revieweeId")
    val revieweeId: Int,

    val rating: Int,

    val comment: String,

    @SerializedName("createdAt")
    val createdAt: String? = null

)