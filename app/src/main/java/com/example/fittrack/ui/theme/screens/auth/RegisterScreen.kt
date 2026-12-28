package com.example.fittrack.ui.screens.auth

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
fun RegisterScreen(
    onNavigateLogin: () -> Unit,
    onRegisterSuccess: () -> Unit,
    authViewModel: AuthViewModel
) {
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }
    var validationMessage by remember { mutableStateOf("") }

    val state = authViewModel.uiState

    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess && state.user != null) {
            onRegisterSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 28.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "FitTrack",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = FitMint
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = "🌿", fontSize = 28.sp)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Start your fitness journey! 💪✨",
            color = TextGray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Create Account 🎉",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )

        Text(
            text = "Buat akun untuk mulai menggunakan FitTrack",
            color = TextGray,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = nama,
            onValueChange = {
                nama = it
                validationMessage = ""
                authViewModel.resetState()
            },
            label = { Text("Nama lengkap") },
            placeholder = { Text("Masukkan nama") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                validationMessage = ""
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

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                validationMessage = ""
                authViewModel.resetState()
            },
            label = { Text("Password") },
            placeholder = { Text("Minimal 8 karakter") },
            singleLine = true,
            visualTransformation = if (passwordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
                validationMessage = ""
            },
            label = { Text("Konfirmasi password") },
            singleLine = true,
            visualTransformation = if (passwordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = {
                TextButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Text(
                        if (passwordVisible) "Sembunyikan"
                        else "Lihat",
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

        val displayedMessage = validationMessage.ifBlank {
            state.message
        }

        if (displayedMessage.isNotBlank()) {
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = displayedMessage,
                color = if (
                    validationMessage.isNotBlank()
                ) {
                    MaterialTheme.colorScheme.error
                } else if (state.isSuccess) {
                    FitMint
                } else {
                    MaterialTheme.colorScheme.error
                },
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                validationMessage = ""

                when {
                    nama.isBlank() ||
                            email.isBlank() ||
                            password.isBlank() ||
                            confirmPassword.isBlank() -> {
                        validationMessage =
                            "Semua kolom wajib diisi."
                    }

                    !Patterns.EMAIL_ADDRESS
                        .matcher(email.trim()).matches() -> {
                        validationMessage =
                            "Format email tidak valid."
                    }

                    password.length < 8 -> {
                        validationMessage =
                            "Password minimal 8 karakter."
                    }

                    password != confirmPassword -> {
                        validationMessage =
                            "Konfirmasi password tidak cocok."
                    }

                    else -> {
                        authViewModel.register(
                            nama = nama,
                            email = email,
                            password = password
                        )
                    }
                }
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
                    text = "Register",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Sudah punya akun?",
                color = TextGray
            )

            TextButton(
                onClick = onNavigateLogin
            ) {
                Text(
                    text = "Login",
                    color = FitMint,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
