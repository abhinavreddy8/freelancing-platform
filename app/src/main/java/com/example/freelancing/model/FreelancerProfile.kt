package com.example.freelancing.model

data class FreelancerProfile(

    val id: Int? = null,

    val userId: Int,

    val profession: String,

    val bio: String,

    val experience: Int,

    val phone: String,

    val address: String,

    val linkedinUrl: String,

    val githubUrl: String,

    val otherProfileUrl: String,

    val resumeUrl: String,

    val portfolioUrl: String,

    val profilePhoto: String
)