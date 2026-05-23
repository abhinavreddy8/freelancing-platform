package com.example.freelancing.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freelancing.model.Bug
import com.example.freelancing.model.BugRequest
import com.example.freelancing.model.Submission
import com.example.freelancing.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SubmissionViewModel : ViewModel() {

    private val _submissions = MutableStateFlow<List<Submission>>(emptyList())
    val submissions: StateFlow<List<Submission>> = _submissions
    suspend fun getLatestSubmission(
        projectId: Int
    ): Submission? {

        return try {

            RetrofitInstance.api
                .getLatestSubmission(projectId)

        } catch (e: Exception) {

            null
        }
    }

    fun fetchSubmissions(projectId: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getSubmissions(projectId)

                println("API RESPONSE = $response") // 🔥 debug

                _submissions.value = response

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun acceptWork(submissionId: Int) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.acceptWork(submissionId)

                _submissions.value = _submissions.value.map {
                    if (it.id == submissionId) it.copy(status = "ACCEPTED")
                    else it
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


    fun reportBug(
        submissionId: Int,
        projectId: Int,
        freelancerId: Int,
        title: String,
        description: String
    ) {
        viewModelScope.launch {
            try {
                // mark submission as bug
                RetrofitInstance.api.markBug(submissionId)

                // create bug entry
                RetrofitInstance.api.createBug(
                    BugRequest(
                        projectId = projectId,
                        freelancerId = freelancerId,
                        title = title,
                        description = description
                    )
                )

                _submissions.value = _submissions.value.map {
                    if (it.id == submissionId) it.copy(status = "BUG")
                    else it
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}