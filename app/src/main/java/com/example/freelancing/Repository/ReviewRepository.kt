package com.example.freelancing.repository

import com.example.freelancing.model.Review
import com.example.freelancing.network.RetrofitInstance

class ReviewRepository {

    suspend fun getReviews(userId: Int): List<Review> {

        return RetrofitInstance.api.getReviews(userId)

    }

    suspend fun addReview(review: Review) {

        RetrofitInstance.api.addReview(review)

    }

}