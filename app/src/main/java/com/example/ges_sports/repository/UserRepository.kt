package com.example.ges_sports.repository

import com.example.ges_sports.models.User

interface UserRepository {
    //Obteber lista con todos los usuarios
    suspend fun getAllUsers(): List<User>

    //Lista de usuarios por rol
    suspend fun getUsersByRole(rol: String): List<User>

    //Obtener usuario por id
    suspend fun getUserById(id: Int): User?

    //Crea un usuario nuevo
    suspend fun addUser(user: User): User

    //Actualizar usuario existente (true si se ha podido actualizar)
    suspend fun updateUser(user: User): Boolean

    //Eliminar usuario por id (true si se ha eliminado alguna)
    suspend fun deleteUser(user: User): Boolean
}