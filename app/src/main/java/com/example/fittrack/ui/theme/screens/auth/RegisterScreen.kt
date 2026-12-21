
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fittrack.viewmodel.AuthViewModel

private val RegisterGreen = Color(0xFF238B65)
private val RegisterBackground = Color(0xFFF6F8F6)

@Composable
fun RegisterScreen(
    onNavigateLogin: () -> Unit,
    onRegisterSuccess: () -> Unit,
    authViewModel: AuthViewModel = viewModel()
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
            .background(RegisterBackground)
            .padding(horizontal = 28.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "FitTrack",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = RegisterGreen
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Start your fitness journey!",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Create Account",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF26352E)
        )

        Text(
            text = "Buat akun untuk mulai menggunakan FitTrack",
            color = Color.Gray,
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
            shape = RoundedCornerShape(14.dp)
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
            shape = RoundedCornerShape(14.dp)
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
            shape = RoundedCornerShape(14.dp)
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
                        else "Lihat"
                    )
                }
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp)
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
                    RegisterGreen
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

                    !android.util.Patterns.EMAIL_ADDRESS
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
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = RegisterGreen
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
                color = Color.Gray
            )

            TextButton(
                onClick = onNavigateLogin
            ) {
                Text(
                    text = "Login",
                    color = RegisterGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
