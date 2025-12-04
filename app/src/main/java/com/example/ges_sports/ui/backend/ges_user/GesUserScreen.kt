package com.example.ges_sports.ui.backend.ges_user


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.ges_sports.models.User
import com.example.ges_sports.models.UserRoles

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GesUserScreen(navController: NavHostController) {

    val viewModel: GesUserViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val users = viewModel.users
    val selectedRole = viewModel.selectedRole
    val search = viewModel.searchQuery

    var userToDelete by remember { mutableStateOf<User?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestión de usuarios") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("usuarioForm") }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Añadir usuario")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Barra de búsqueda
            OutlinedTextField(
                value = search,
                onValueChange = { viewModel.setSearchQuery(it) },
                label = { Text("Buscar por nombre o email") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Filtros por rol
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedRole == null,
                    onClick = { viewModel.setRoleFilter(null) },
                    label = { Text("Todos") }
                )

                UserRoles.allRoles.forEach { (codigo, etiqueta) ->
                    FilterChip(
                        selected = selectedRole == codigo,
                        onClick = { viewModel.setRoleFilter(codigo) },
                        label = { Text(etiqueta) }
                    )
                }
            }

            // Estado vacío
            if (users.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No hay usuarios todavía, pulsa + para crear uno")
                }
            } else {
                // Lista de usuarios
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(users) { user ->
                        UserCard(
                            user = user,
                            onEdit = {
                                navController.navigate("usuarioForm/${user.id}")
                            },
                            onDelete = {
                                userToDelete = user
                            }
                        )
                    }
                }
            }

            // Diálogo de confirmación de borrado
            if (userToDelete != null) {
                AlertDialog(
                    onDismissRequest = { userToDelete = null },
                    confirmButton = {
                        TextButton(onClick = {
                            userToDelete?.let { viewModel.deleteUser(it) }
                            userToDelete = null
                        }) {
                            Text("Eliminar")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { userToDelete = null }) {
                            Text("Cancelar")
                        }
                    },
                    title = { Text("Eliminar usuario") },
                    text = { Text("¿Seguro que deseas eliminar a ${userToDelete?.nombre}?") }
                )
            }
        }
    }
}

@Composable
private fun UserCard(
    user: User,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Avatar con inicial
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = user.nombre.firstOrNull()?.uppercase() ?: "?",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(user.nombre, fontWeight = FontWeight.SemiBold)
                Text(user.email, style = MaterialTheme.typography.bodyMedium)
                AssistChip(
                    onClick = {},
                    label = { Text(user.rol) }
                )
            }

            IconButton(onClick = onEdit) {
                Icon(Icons.Default.Edit, contentDescription = "Editar")
            }

            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Borrar")
            }
        }
    }
}