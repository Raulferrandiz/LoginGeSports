package com.example.ges_sports.ui.backend.ges_user

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.ges_sports.models.User
import com.example.ges_sports.models.UserRoles

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddUserScreen(
    navController: NavHostController,
    userId: Int? = null
) {
    val viewModel: GesUserViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val usuarios = viewModel.users

    val usuarioEditar = usuarios.find { it.id == userId }

    var nombre by remember { mutableStateOf(usuarioEditar?.nombre ?: "") }
    var email by remember { mutableStateOf(usuarioEditar?.email ?: "") }
    var password by remember { mutableStateOf(usuarioEditar?.password ?: "") }
    var rol by remember { mutableStateOf(usuarioEditar?.rol ?: "JUGADOR") }
    var error by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (usuarioEditar == null) "Crear usuario" else "Editar usuario")
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                modifier = Modifier.fillMaxWidth()
            )

            Text("Rol")

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserRoles.allRoles.forEach { (codigo, etiqueta) ->
                    FilterChip(
                        selected = rol == codigo,
                        onClick = { rol = codigo },
                        label = { Text(etiqueta) }
                    )
                }
            }

            if (error != null) {
                Text(
                    text = error!!,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    // Validación básica
                    if (nombre.isBlank() || email.isBlank() || password.isBlank()) {
                        error = "Todos los campos son obligatorios"
                        return@Button
                    }

                    val user = if (usuarioEditar == null) {
                        // Crear
                        User(
                            id = 0, // el repo generará el id
                            nombre = nombre,
                            email = email,
                            password = password,
                            rol = rol
                        )
                    } else {
                        // Actualizar
                        usuarioEditar.copy(
                            nombre = nombre,
                            email = email,
                            password = password,
                            rol = rol
                        )
                    }

                    if (usuarioEditar == null) {
                        viewModel.addUser(user)
                    } else {
                        viewModel.updateUser(user)
                    }

                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (usuarioEditar == null) "Guardar" else "Actualizar")
            }
        }
    }
}