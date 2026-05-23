package com.example.freelancing.repository

import com.example.freelancing.model.ClientProfile
import com.example.freelancing.network.RetrofitInstance

class ClientProfileRepository {

    suspend fun getProfile(
        userId: Int
    ): ClientProfile {

        return RetrofitInstance.api
            .getClientProfile(userId)
    }
}