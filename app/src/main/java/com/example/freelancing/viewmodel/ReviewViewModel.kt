package com.example.freelancing.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freelancing.model.Review
import com.example.freelancing.repository.ReviewRepository
import kotlinx.coroutines.launch

class ReviewViewModel : ViewModel() {

    private val repo = ReviewRepository()

    var reviews = mutableStateListOf<Review>()
        private set

    fun addReview(review: Review) {

        viewModelScope.launch {

            try {

                repo.addReview(review)

                fetchReviews(review.revieweeId)

            } catch (e: Exception) {

                e.printStackTrace()

            }

        }

    }



    fun fetchReviews(userId: Int) {

        viewModelScope.launch {

            try {

                val result =
                    repo.getReviews(userId)

                reviews.clear()

                reviews.addAll(result)

            } catch (e: Exception) {

                e.printStackTrace()

            }

        }

    }


}