package com.example.fittrack.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.viewmodel.AuthViewModel

private val SportGreen = Color(0xFF174C3C)
private val SportMint = Color(0xFF26966F)
private val SportBackground = Color(0xFFF5F8F6)
private val SportLight = Color(0xFFE8F5EE)
private val SportText = Color(0xFF1E293B)
private val SportGray = Color(0xFF718096)
private val SportGold = Color(0xFFF2B84B)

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
            .background(SportBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = 26.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo
        Box(
            modifier = Modifier
                .size(76.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(SportGreen),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.FitnessCenter,
                contentDescription = "FitTrack",
                tint = Color.White,
                modifier = Modifier.size(38.dp)
            )
        }

        Spacer(Modifier.height(14.dp))

        Text(
            text = "FitTrack",
            fontSize = 34.sp,
            fontWeight = FontWeight.ExtraBold,
            color = SportGreen
        )

        Text(
            text = "MOVE BETTER. LIVE HEALTHIER.",
            fontSize = 11.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.SemiBold,
            color = SportMint
        )

        Spacer(Modifier.height(38.dp))

        // Welcome
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Selamat Datang Kembali!",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = SportText
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Masuk dan lanjutkan perjalanan sehatmu.",
                fontSize = 13.sp,
                color = SportGray
            )
        }

        Spacer(Modifier.height(26.dp))

        // Email
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                authViewModel.resetState()
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Email") },
            placeholder = { Text("Masukkan email") },
            leadingIcon = {
                Icon(
                    Icons.Default.Mail,
                    contentDescription = null,
                    tint = SportMint
                )
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            shape = RoundedCornerShape(15.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = SportMint,
                unfocusedBorderColor = Color(0xFFD8E3DC),
                focusedLabelColor = SportMint,
                cursorColor = SportMint
            )
        )

        Spacer(Modifier.height(15.dp))

        // Password
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                authViewModel.resetState()
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Password") },
            placeholder = { Text("Masukkan password") },
            leadingIcon = {
                Icon(
                    Icons.Default.Lock,
                    contentDescription = null,
                    tint = SportMint
                )
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Icon(
                        imageVector = if (passwordVisible) {
                            Icons.Default.VisibilityOff
                        } else {
                            Icons.Default.Visibility
                        },
                        contentDescription = "Tampilkan password",
                        tint = SportGray
                    )
                }
            },
            visualTransformation = if (passwordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            shape = RoundedCornerShape(15.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = SportMint,
                unfocusedBorderColor = Color(0xFFD8E3DC),
                focusedLabelColor = SportMint,
                cursorColor = SportMint
            )
        )

        // Login message
        if (state.message.isNotBlank()) {
            Spacer(Modifier.height(12.dp))

            Text(
                text = state.message,
                color = if (state.isSuccess) {
                    SportMint
                } else {
                    MaterialTheme.colorScheme.error
                },
                fontSize = 13.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(Modifier.height(24.dp))

        // Login button
        Button(
            onClick = {
                authViewModel.login(email, password)
            },
            enabled = !state.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = SportGreen,
                disabledContainerColor = SportGray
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
                    text = "Masuk",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.width(9.dp))

                Icon(
                    imageVector = Icons.Default.FitnessCenter,
                    contentDescription = null,
                    modifier = Modifier.size(19.dp)
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        // Register navigation
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Belum punya akun?",
                color = SportGray,
                fontSize = 13.sp
            )

            TextButton(onClick = onNavigateRegister) {
                Text(
                    text = "Daftar sekarang",
                    color = SportMint,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
        }

        Spacer(Modifier.height(28.dp))

        // Footer
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(SportGold)
            )

            Spacer(Modifier.width(7.dp))

            Text(
                text = "Small steps. Stronger every day.",
                color = SportGray,
                fontSize = 11.sp
            )
        }
    }
}
