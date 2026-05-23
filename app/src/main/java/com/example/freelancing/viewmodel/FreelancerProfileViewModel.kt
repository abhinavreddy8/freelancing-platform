package com.example.freelancing.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freelancing.model.FreelancerProfile
import com.example.freelancing.network.RetrofitInstance
import com.example.freelancing.repository.FreelancerProfileRepository
import kotlinx.coroutines.launch

class FreelancerProfileViewModel : ViewModel() {

    private val repo = FreelancerProfileRepository()

    var profile = mutableStateOf<FreelancerProfile?>(null)
        private set

    fun loadProfile(userId: Int) {

        viewModelScope.launch {

            try {

                profile.value = repo.getProfile(userId)

            } catch (e: Exception) {

                e.printStackTrace()

            }
        }
    }
    fun updateProfile(
        profile: FreelancerProfile
    ) {

        viewModelScope.launch {

            try {

                if(profile.id == null){

                    RetrofitInstance.api
                        .createFreelancerProfile(
                            profile
                        )

                }else{

                    RetrofitInstance.api
                        .updateFreelancerProfile(
                            profile
                        )
                }

                loadProfile(profile.userId)

            } catch (e: Exception) {

                e.printStackTrace()

            }
        }
    }
}