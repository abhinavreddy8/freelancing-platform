package com.example.freelancing.model

data class ClientProfile(

    val id: Int? = null,

    val userId: Int,

    val companyName: String,

    val companyDescription: String,

    val profession: String,

    val phone: String,

    val address: String,

    val linkedinUrl: String,

    val githubUrl: String,

    val website: String,

    val otherProfileUrl: String,

    val totalProjectsPosted: Int,

    val totalSpent: Double,

    val profilePhoto: String
)