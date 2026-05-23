package com.example.freelancing.repository

import com.example.freelancing.model.FreelancerProfile
import com.example.freelancing.network.RetrofitInstance

class FreelancerProfileRepository {

    suspend fun getProfile(
        userId: Int
    ): FreelancerProfile {

        return RetrofitInstance.api
            .getFreelancerProfile(userId)
    }
}