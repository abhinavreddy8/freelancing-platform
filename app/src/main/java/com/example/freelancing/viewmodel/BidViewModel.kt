package com.example.freelancing.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

import com.example.freelancing.model.Bid
import com.example.freelancing.model.SubmissionRequest
import com.example.freelancing.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import com.example.freelancing.model.GeneratedTeam
import com.example.freelancing.session.SessionManager

class BidViewModel : ViewModel() {

    private val _projectBids = MutableStateFlow<List<Bid>>(emptyList())
    val projectBids: StateFlow<List<Bid>> = _projectBids
    private val _message = MutableSharedFlow<String>()
    val message = _message.asSharedFlow()
    private val _contracts = MutableStateFlow<List<Bid>>(emptyList())
    val contracts: StateFlow<List<Bid>> = _contracts
    private val _generatedTeam =
        MutableStateFlow<List<Bid>>(
            emptyList()
        )

    val generatedTeam =
        _generatedTeam
    fun resetSubmitState() {
        _submitSuccess.value = false
    }
    private val _generatedTeams =

        MutableStateFlow<List<GeneratedTeam>>(
            emptyList()
        )

    val generatedTeams =
        _generatedTeams

    fun fetchBidsByProject(projectId: Int) {
        viewModelScope.launch {
            try {
                _projectBids.value =
                    RetrofitInstance.api.getBidsByProject(projectId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun generateTeams(

        projectId: Int,

        size: Int
    ) {

        viewModelScope.launch {

            try {

                android.util.Log.d(
                    "TEAM_DEBUG",
                    "INSIDE VIEWMODEL"
                )

                val response =

                    RetrofitInstance.api
                        .generateTeams(
                            projectId,
                            size
                        )

                android.util.Log.d(
                    "TEAM_DEBUG",
                    response.toString()
                )

                _generatedTeams.value =
                    response

            } catch (e: Exception) {

                android.util.Log.e(
                    "TEAM_DEBUG",
                    "API FAILED",
                    e
                )

                e.printStackTrace()
            }
        }
    }

    fun updateBidStatus(projectId: Int, bidId: Int, status: String) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.updateBidStatus(bidId, status)

                // 🔥 refresh cleanly
                fetchBidsByProject(projectId)

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    private val _bids = MutableStateFlow<List<Bid>>(emptyList())
    val bids: StateFlow<List<Bid>> = _bids

    fun fetchFreelancerBids(freelancerId: Int) {
        viewModelScope.launch {
            try {
                _bids.value =
                    RetrofitInstance.api.getBidsByFreelancer(freelancerId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun fetchAllBids() {
        viewModelScope.launch {
            try {
                _bids.value = RetrofitInstance.api.getAllBids()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun deleteBid(bidId: Int) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.deleteBid(bidId)

                // 🔥 refresh list after delete
                fetchFreelancerBids(
                    SessionManager.userId
                )

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun fetchBids(projectId: Int) {
        viewModelScope.launch {
            _bids.value = RetrofitInstance.api.getBids(projectId)
        }
    }
    fun acceptBid(projectId: Int, bid: Bid) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.acceptBid(
                    bidId = bid.id,
                    projectId = projectId,
                    freelancerId = bid.freelancerId
                )

                val updatedBids = RetrofitInstance.api.getBidsByProject(projectId)

                // 🔥 IMPORTANT FIX
                _projectBids.value = updatedBids.toList()

            } catch (e: Exception) {
                Log.e("BidVM", "Accept error", e)
            }
        }
    }

    // ✅ REJECT
    fun rejectBid(projectId: Int, bidId: Int) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.rejectBid(bidId)

                val updatedBids = RetrofitInstance.api.getBidsByProject(projectId)

                // 🔥 IMPORTANT FIX
                _projectBids.value = updatedBids.toList()

            } catch (e: Exception) {
                Log.e("BidVM", "Reject error", e)
            }
        }
    }
    fun fetchClientBids(clientId: Int) {
        viewModelScope.launch {
            try {
                _bids.value = RetrofitInstance.api.getBidsByClient(clientId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


    fun fetchClientContracts(clientId: Int) {
        viewModelScope.launch {
            try {
                _contracts.value =
                    RetrofitInstance.api.getClientContracts(clientId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    private val _submitSuccess = MutableStateFlow(false)
    val submitSuccess: StateFlow<Boolean> = _submitSuccess

    fun submitWork(projectId: Int, fileUrl: String, refUrl: String) {
        viewModelScope.launch {
            try {

                val response = RetrofitInstance.api.submitWork(
                    SubmissionRequest(
                        projectId = projectId,
                        freelancerId =
                            SessionManager.userId,
                        fileUrl = fileUrl,
                        referenceLink = refUrl
                    )
                )

                Log.d("SUBMIT", "SUCCESS: $response")

                _submitSuccess.value = true   // 🔥 ADD THIS LINE

            } catch (e: Exception) {
                Log.e("SUBMIT", "ERROR", e)
            }
        }
    }
    fun generateTeam(

        projectId: Int,

        size: Int
    ) {

        viewModelScope.launch {

            try {

                _generatedTeam.value =
                    RetrofitInstance.api.generateTeam(
                        projectId,
                        size
                    )

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }
}