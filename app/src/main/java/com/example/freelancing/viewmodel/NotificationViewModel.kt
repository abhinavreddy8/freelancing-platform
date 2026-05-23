package com.example.freelancing.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freelancing.model.Notification
import com.example.freelancing.network.RetrofitInstance
import kotlinx.coroutines.launch

class NotificationViewModel : ViewModel() {

    var notifications = mutableStateListOf<Notification>()
        private set

    private var lastLoadedUserId: Int = -1

    fun loadNotifications(userId: Int) {
        // ✅ Prevent duplicate loading for same user
        if (userId == lastLoadedUserId && notifications.isNotEmpty()) return

        viewModelScope.launch {
            try {
                Log.d("NOTIF", "Loading notifications for userId: $userId")
                val result = RetrofitInstance.api.getNotifications(userId)
                Log.d("NOTIF", "Fetched ${result.size} notifications: ${result.map { it.type }}")
                notifications.clear()
                notifications.addAll(result)
                lastLoadedUserId = userId
            } catch (e: Exception) {
                Log.e("NOTIF", "Failed to load notifications: ${e.message}")
                e.printStackTrace()
            }
        }
    }

    fun markAsRead(id: Int) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.markAsRead(id)
                // ✅ Update local state immediately so UI reflects change
                val index = notifications.indexOfFirst { it.id == id }
                if (index != -1) {
                    val old = notifications[index]
                    notifications[index] = old.copy(isRead = true)
                }
            } catch (e: Exception) {
                Log.e("NOTIF", "Failed to mark as read: ${e.message}")
                e.printStackTrace()
            }
        }
    }
}