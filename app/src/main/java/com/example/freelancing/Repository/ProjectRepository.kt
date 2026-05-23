package com.example.freelancing.repository

import com.example.freelancing.model.Project
import com.example.freelancing.network.RetrofitInstance

class ProjectRepository {

    suspend fun getClientProjects(clientId: Int): List<Project> {
        return RetrofitInstance.api.getClientProjects(clientId)
    }

    suspend fun createProject(project: Project) {
        try {
            RetrofitInstance.api.createProject(project)
        } catch (e: Exception) {
            throw e // bubble it up so ViewModel can catch it
        }
    }

    // 🔥 ADD THIS
    suspend fun getProjectById(id: Int): Project {
        return RetrofitInstance.api.getProjectById(id)
    }

    suspend fun updateProject(id: Int, project: Project) {
        RetrofitInstance.api.updateProject(id, project)
    }

    suspend fun deleteProject(id: Int) {
        RetrofitInstance.api.deleteProject(id)
    }
}