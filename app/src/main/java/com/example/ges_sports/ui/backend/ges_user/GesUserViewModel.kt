package com.example.ges_sports.ui.backend.ges_user

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ges_sports.data.DataUserRepository
import com.example.ges_sports.models.User
import com.example.ges_sports.repository.UserRepository
import kotlinx.coroutines.launch

class GesUserViewModel : ViewModel() {

    // Repositorio único compartido para toda la app
    private val repository: UserRepository = DataUserRepository

    var users by mutableStateOf<List<User>>(emptyList())
        private set

    var selectedRole by mutableStateOf<String?>(null)
        private set

    init {
        loadUsers()
    }

    private fun applyFilters(baseList: List<User>): List<User> {
        var filtered = baseList

        selectedRole?.let { rol ->
            filtered = filtered.filter { it.rol == rol }
        }

        return filtered
    }

    fun loadUsers() {
        viewModelScope.launch {
            val base = repository.getAllUsers()
            users = applyFilters(base)
        }
    }

    fun onRoleFilterChange(role: String?) {
        selectedRole = role
        loadUsers()
    }

    fun addUser(user: User) {
        viewModelScope.launch {
            repository.addUser(user)
            loadUsers()
        }
    }

    fun updateUser(user: User) {
        viewModelScope.launch {
            repository.updateUser(user)
            loadUsers()
        }
    }

    fun deleteUser(user: User) {
        viewModelScope.launch {
            repository.deleteUser(user)
            loadUsers()
        }
    }
}