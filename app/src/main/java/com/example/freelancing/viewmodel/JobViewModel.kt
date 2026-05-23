package com.example.freelancing.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.freelancing.model.BidRequest
import com.example.freelancing.model.Job
import com.example.freelancing.network.RetrofitInstance
import com.example.freelancing.session.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class JobViewModel : ViewModel() {

    private val _jobs = MutableStateFlow<List<Job>>(emptyList())
    val jobs: StateFlow<List<Job>> = _jobs
    private val _selectedJob = MutableStateFlow<Job?>(null)
    val selectedJob: StateFlow<Job?> = _selectedJob
    private val _bidSuccess = MutableStateFlow(false)
    val bidSuccess: StateFlow<Boolean> = _bidSuccess
    private val _bidError = MutableStateFlow<String?>(null)
    val bidError: StateFlow<String?> = _bidError

    init {
        fetchJobs()
    }

    fun fetchJobs() {
        viewModelScope.launch {
            try {
                _jobs.value = RetrofitInstance.api.getJobs()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun fetchJobById(id: Int) {
        viewModelScope.launch {
            try {
                _selectedJob.value = RetrofitInstance.api.getJobById(id)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun placeBid(projectId: Int, amount: Double, proposal: String) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.placeBid(
                    BidRequest(
                        projectId = projectId,
                        freelancerId =
                            SessionManager.userId,
                        bidAmount = amount,
                        proposal = proposal
                    )
                )
                _bidSuccess.value = true
                _bidError.value = null
            } catch (e: Exception) {
                e.printStackTrace()

                if (e.message?.contains("400") == true) {
                    _bidError.value = "Bid already placed. Withdraw to place again"
                } else {
                    _bidError.value = "Something went wrong"
                }
            }
        }
    }
}