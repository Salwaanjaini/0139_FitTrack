package com.example.fittrack.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.viewmodel.AuthViewModel

private val FitMint = Color(0xFF10B981)
private val FitBackground = Color(0xFFF4FBF7)
private val TextDark = Color(0xFF1E293B)
private val TextGray = Color(0xFF64748B)

@Composable
fun LoginScreen(
    onNavigateRegister: () -> Unit,
    onLoginSuccess: () -> Unit,
    authViewModel: AuthViewModel
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val state = authViewModel.uiState

    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess && state.user != null) {
            onLoginSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitBackground)
            .padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "FitTrack",
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                color = FitMint
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = "🌿", fontSize = 30.sp)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Your daily fitness companion ✨",
            color = TextGray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(36.dp))

        Text(
            text = "Welcome Back! 👋",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )

        Text(
            text = "Login untuk melanjutkan aktivitas sehatmu",
            color = TextGray,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                authViewModel.resetState()
            },
            label = { Text("Email") },
            placeholder = { Text("Masukkan email") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                authViewModel.resetState()
            },
            label = { Text("Password") },
            placeholder = { Text("Masukkan password") },
            singleLine = true,
            visualTransformation = if (passwordVisible)
                VisualTransformation.None
            else PasswordVisualTransformation(),
            trailingIcon = {
                TextButton(
                    onClick = { passwordVisible = !passwordVisible }
                ) {
                    Text(
                        if (passwordVisible) "Sembunyikan" else "Lihat",
                        color = FitMint,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        if (state.message.isNotBlank()) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = state.message,
                color = if (state.isSuccess) FitMint
                else MaterialTheme.colorScheme.error,
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                authViewModel.login(email, password)
            },
            enabled = !state.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = FitMint
            )
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    color = Color.White,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = "Login",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Belum punya akun?",
                color = TextGray
            )

            TextButton(onClick = onNavigateRegister) {
                Text(
                    text = "Daftar sekarang ✨",
                    color = FitMint,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
