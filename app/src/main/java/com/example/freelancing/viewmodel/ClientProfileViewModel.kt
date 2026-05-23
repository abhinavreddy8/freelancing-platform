package com.example.freelancing.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freelancing.model.ClientProfile
import com.example.freelancing.network.RetrofitInstance
import com.example.freelancing.repository.ClientProfileRepository
import kotlinx.coroutines.launch

class ClientProfileViewModel : ViewModel() {

    private val repo = ClientProfileRepository()

    var profile = mutableStateOf<ClientProfile?>(null)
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
    profile: ClientProfile
    ) {

        viewModelScope.launch {

            try {

                if(profile.id == null){

                    RetrofitInstance.api
                        .createClientProfile(
                            profile
                        )

                }else{

                    RetrofitInstance.api
                        .updateClientProfile(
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