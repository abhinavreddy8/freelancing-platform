package com.example.freelancing.model

import com.google.gson.annotations.SerializedName

data class Project(

    val id: Int? = null,

    @SerializedName("clientId")
    val clientId: Int,

    val title: String,

    val description: String,

    val budget: Double,

    val deadline: String,

    val status: String? = null,

    val selectedFreelancer: Int? = null,

    val skills: List<String>? = emptyList()

)