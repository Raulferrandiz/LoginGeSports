package com.example.ges_sports.ui.backend.ges_user

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ges_sports.data.DataUserRepository
import com.example.ges_sports.models.User
import kotlinx.coroutines.launch

class GesUserViewModel(
    private val repository: DataUserRepository = DataUserRepository()
) : ViewModel() {

    var users by mutableStateOf<List<User>>(emptyList())
        private set

    var selectedRole by mutableStateOf<String?>(null)
        private set

    var searchQuery by mutableStateOf("")
        private set

    init {
        loadUsers()
    }

    private fun applyFilters(list: List<User>): List<User> {
        var filtered = list

        selectedRole?.let { rol ->
            filtered = filtered.filter { it.rol == rol }
        }

        if (searchQuery.isNotBlank()) {
            val q = searchQuery.lowercase()
            filtered = filtered.filter {
                it.nombre.lowercase().contains(q) ||
                        it.email.lowercase().contains(q)
            }
        }

        return filtered
    }

    fun loadUsers() {
        viewModelScope.launch {
            val base = repository.getAllUsers()
            users = applyFilters(base)
        }
    }

    fun setRoleFilter(role: String?) {
        selectedRole = role
        loadUsers()
    }

    fun setSearchQuery(query: String) {
        searchQuery = query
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