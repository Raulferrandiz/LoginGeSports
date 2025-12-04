package com.example.ges_sports.registro


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.ges_sports.R
import com.example.ges_sports.domain.LogicLogin

@Composable
fun RegisterScreen(navController: NavHostController) {
    val logic = remember { LogicLogin() }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
        ) {
            //logo ges_sports
            Image(
                painter = painterResource(id = R.drawable.gesports),
                contentDescription = "Logo GeS_Sports",
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 16.dp),
                contentScale = ContentScale.Fit
            )

            //Registrarse (Texto superior)
            Text(
                text = "Registrarse",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(24.dp))

            //correo
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Introduce el correo:") },
                placeholder = { Text("Correo") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(Modifier.height(12.dp))

            //contraseña
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Introduce la contraseña:") },
                placeholder = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(Modifier.height(20.dp))

            //Registrarse
            Button(
                onClick = {
                    try {
                        val user = logic.comprobarLogin(email, password)
                        // Si las credenciales son válidas, lo llevamos a la pantalla de inicio
                        navController.navigate("home/${user.nombre}") {
                            popUpTo("login") { inclusive = true }
                        }
                    } catch (e: IllegalArgumentException) {
                        error = e.message ?: "Error al registrarse"
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFF5A623) // mismo naranja que el login
                )
            ) {
                Text("Registrarse", fontSize = 16.sp)
            }

            if (error.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

        }
    }
}