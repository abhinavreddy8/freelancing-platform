package com.example.freelancing.model

data class ClientContract(

    val id: Int,

    val projectTitle: String,

    val freelancerName: String,

    val bidAmount: String,

    var status: String = "IN_PROGRESS"

)