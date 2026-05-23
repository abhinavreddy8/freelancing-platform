package com.example.freelancing.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freelancing.model.Project
import com.example.freelancing.network.RetrofitInstance
import com.example.freelancing.repository.ProjectRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProjectViewModel : ViewModel() {

    private val repo = ProjectRepository()



    // 🔹 LIST OF PROJECTS
    var projects = mutableStateOf<List<Project>>(emptyList())
        private set

    // 🔥 NEW: SELECTED PROJECT
    var selectedProject = mutableStateOf<Project?>(null)
        private set

    // 🔹 LOAD ALL PROJECTS

    fun loadProjects(clientId: Int) {
        viewModelScope.launch {
            try {
                projects.value = repo.getClientProjects(clientId)
                Log.d("PROJECT_DEBUG", "Projects: ${projects.value}")
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    // 🔥 NEW: LOAD PROJECT BY ID
    fun loadProjectById(id: Int) {
        viewModelScope.launch {
            try {
                val project = repo.getProjectById(id)
                selectedProject.value = project
                Log.d("PROJECT_DEBUG", "Selected Project: $project")
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    // 🔹 ADD PROJECT
    fun addProject(project: Project, clientId: Int) {
        viewModelScope.launch {
            try {
                repo.createProject(project)
                loadProjects(clientId) // 🔥 refresh UI
            } catch (e: Exception) {
                //errorMessage.value = "Error: ${e.message}"
            }
        }
    }
    fun updateProject(id: Int, project: Project, clientId: Int) {
        viewModelScope.launch {
            try {
                repo.updateProject(id, project)
                loadProjects(clientId)         // refresh list
                loadProjectById(id)            // refresh detail screen
            } catch (e: Exception) {
                Log.e("PROJECT_DEBUG", "updateProject failed: ${e.message}")
            }
        }
    }

    fun deleteProject(id: Int, clientId: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                repo.deleteProject(id)
                loadProjects(clientId)         // refresh list
                onSuccess()                    // navigate back
            } catch (e: Exception) {
                Log.e("PROJECT_DEBUG", "deleteProject failed: ${e.message}")
            }
        }
    }
}