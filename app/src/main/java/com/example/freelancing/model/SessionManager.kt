package com.example.freelancing.session

import android.content.Context

object SessionManager {

    private const val PREF_NAME = "freelance_app"

    private const val KEY_USER_ID = "user_id"
    private const val KEY_ROLE = "role"
    private const val KEY_NAME = "name"

    var userId: Int = 0
    var role: String = ""
    var userName: String = ""

    fun saveSession(
        context: Context,
        id: Int,
        userRole: String,
        name: String
    ) {

        userId = id
        role = userRole
        userName = name

        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        prefs.edit()
            .putInt(KEY_USER_ID, id)
            .putString(KEY_ROLE, userRole)
            .putString(KEY_NAME, name)
            .apply()
    }

    fun loadSession(context: Context) {

        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        userId = prefs.getInt(KEY_USER_ID, 0)

        role = prefs.getString(
            KEY_ROLE,
            ""
        ) ?: ""

        userName = prefs.getString(
            KEY_NAME,
            ""
        ) ?: ""
    }

    fun clearSession(context: Context) {

        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        prefs.edit().clear().apply()

        userId = 0
        role = ""
        userName = ""
    }
}