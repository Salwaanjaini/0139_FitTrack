
package com.example.fittrack.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.data.model.User
import com.example.fittrack.viewmodel.ProfileViewModel

private val SportGreen = Color(0xFF174C3C)
private val SportMint = Color(0xFF26966F)
private val SportBackground = Color(0xFFF5F8F6)
private val SportLight = Color(0xFFE8F5EE)
private val SportText = Color(0xFF1E293B)
private val SportGray = Color(0xFF718096)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    user: User?,
    viewModel: ProfileViewModel,
    onBack: () -> Unit,
    onProfileUpdated: (User) -> Unit
) {
    val state = viewModel.uiState.value

    LaunchedEffect(user) {
        viewModel.setUser(user)
    }

    val currentUser = state.user ?: user

    var nama by remember(currentUser) {
        mutableStateOf(currentUser?.nama ?: "")
    }

    var email by remember(currentUser) {
        mutableStateOf(currentUser?.email ?: "")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SportBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = SportGreen
                )
            }

            Spacer(Modifier.width(8.dp))

            Column {
                Text(
                    text = "Profil Pengguna",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = SportGreen
                )

                Text(
                    text = "Kelola informasi akun FitTrack",
                    fontSize = 12.sp,
                    color = SportGray
                )
            }
        }

        // Profile card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(104.dp)
                        .clip(CircleShape)
                        .background(SportLight)
                        .border(3.dp, SportMint, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = currentUser?.nama
                            ?.take(1)
                            ?.uppercase() ?: "U",
                        fontSize = 40.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = SportGreen
                    )
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    text = currentUser?.nama ?: "Pengguna FitTrack",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = SportText
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    text = currentUser?.email ?: "-",
                    fontSize = 13.sp,
                    color = SportGray
                )

                Spacer(Modifier.height(14.dp))

                Surface(
                    color = SportLight,
                    shape = RoundedCornerShape(50.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(
                            horizontal = 14.dp,
                            vertical = 8.dp
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Badge,
                            contentDescription = null,
                            tint = SportMint,
                            modifier = Modifier.size(16.dp)
                        )

                        Spacer(Modifier.width(6.dp))

                        Text(
                            text = "PERAN: ${
                                currentUser?.role?.uppercase() ?: "USER"
                            }",
                            color = SportGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(22.dp))

        // Edit account
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Informasi Akun",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = SportGreen
                )

                Text(
                    text = "Perbarui informasi pribadi akunmu.",
                    fontSize = 12.sp,
                    color = SportGray
                )

                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Nama Lengkap") },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = null,
                            tint = SportMint
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SportMint,
                        unfocusedBorderColor = Color(0xFFD8E3DC),
                        focusedLabelColor = SportMint,
                        cursorColor = SportMint
                    )
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Email") },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Email,
                            contentDescription = null,
                            tint = SportMint
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SportMint,
                        unfocusedBorderColor = Color(0xFFD8E3DC),
                        focusedLabelColor = SportMint,
                        cursorColor = SportMint
                    )
                )

                Button(
                    enabled = !state.isLoading &&
                            (
                                    nama.trim() != currentUser?.nama ||
                                            email.trim() != currentUser?.email
                                    ),
                    onClick = {
                        viewModel.updateProfile(nama, email) { updated ->
                            onProfileUpdated(updated)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SportGreen,
                        disabledContainerColor = Color(0xFFDCE5DF)
                    )
                ) {
                    if (state.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(21.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            Icons.Default.Save,
                            contentDescription = null
                        )

                        Spacer(Modifier.width(9.dp))

                        Text(
                            text = "Simpan Perubahan",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Feedback
        if (!state.message.isNullOrBlank()) {
            Spacer(Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (state.isSuccess) {
                        SportLight
                    } else {
                        Color(0xFFFFEBEE)
                    }
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = state.message,
                        modifier = Modifier.weight(1f),
                        fontSize = 13.sp,
                        color = if (state.isSuccess) {
                            SportGreen
                        } else {
                            Color(0xFFD32F2F)
                        }
                    )

                    TextButton(
                        onClick = viewModel::clearMessage
                    ) {
                        Text(
                            "Tutup",
                            color = SportMint
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(28.dp))
    }
}
