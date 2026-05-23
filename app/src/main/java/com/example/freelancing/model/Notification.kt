package com.example.freelancing.model

import com.google.gson.annotations.SerializedName

data class Notification(

    val id: Int,

    @SerializedName("userId")
    val userId: Int,

    val title: String,

    val message: String,

    val type: String,

    @SerializedName("referenceId")
    val referenceId: Int?,

    @SerializedName("read")
    val isRead: Boolean

)