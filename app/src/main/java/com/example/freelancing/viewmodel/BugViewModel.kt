package com.example.freelancing.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freelancing.model.Bug
import com.example.freelancing.model.SubmissionRequest
import com.example.freelancing.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BugViewModel : ViewModel() {

    private val _bugs = MutableStateFlow<List<Bug>>(emptyList())
    val bugs: StateFlow<List<Bug>> = _bugs

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _fixSuccess = MutableStateFlow(false)
    val fixSuccess: StateFlow<Boolean> = _fixSuccess

    fun fetchBugs(projectId: Int) {
        if (projectId == 0) return
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val response = RetrofitInstance.api.getBugsByProject(projectId)
                println("BUGS FROM DB = $response")
                _bugs.value = response
            } catch (e: Exception) {
                println("BUGS FETCH ERROR: ${e.message}")
                _error.value = "Failed to load bugs: ${e.message}"
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun submitFix(bugId: Int) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.updateBugStatus(bugId, "FIX_SUBMITTED")
                _bugs.value = _bugs.value.map {
                    if (it.id == bugId) it.copy(status = "FIX_SUBMITTED") else it
                }
                _fixSuccess.value = true
            } catch (e: Exception) {
                _error.value = "Failed to submit fix: ${e.message}"
                e.printStackTrace()
            }
        }
    }
    fun submitFixWithFiles(
        bugId: Int,
        projectId: Int,
        freelancerId: Int,
        fileUrl: String,
        referenceLink: String
    ) {
        viewModelScope.launch {
            try {
                // 1. Update bug status in backend
                RetrofitInstance.api.updateBugStatus(bugId, "FIX_SUBMITTED")

                // 2. Submit work (already working)
                RetrofitInstance.api.submitWork(
                    SubmissionRequest(
                        projectId = projectId,
                        freelancerId = freelancerId,
                        fileUrl = fileUrl,
                        referenceLink = referenceLink
                    )
                )

                // 🔥 3. UPDATE UI LOCALLY (ADD HERE)
                _bugs.value = _bugs.value.map {
                    if (it.id == bugId) it.copy(status = "FIX_SUBMITTED")
                    else it
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}