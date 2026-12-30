package com.example.fittrack.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.data.model.User
import com.example.fittrack.viewmodel.ProfileViewModel

private val UserFitGreen = Color(0xFF238B65)
private val UserDarkGreen = Color(0xFF155E44)
private val UserBackground = Color(0xFFF6F8F6)
private val UserLightGreen = Color(0xFFE8F5E9)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserManagementScreen(
    viewModel: ProfileViewModel,
    onBack: () -> Unit
) {
    val state = viewModel.uiState.value

    var searchQuery by remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {
        viewModel.loadUsersList()
    }

    val filteredUsers = remember(
        state.usersList,
        searchQuery
    ) {
        if (searchQuery.isBlank()) {
            state.usersList
        } else {
            state.usersList.filter { user ->
                user.nama.contains(
                    searchQuery,
                    ignoreCase = true
                ) || user.email.contains(
                    searchQuery,
                    ignoreCase = true
                )
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(UserBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {

        // HEADER
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 12.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = UserFitGreen
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Kelola Pengguna",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = UserFitGreen
                )

                Text(
                    text = "Daftar seluruh akun terdaftar",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Surface(
                color = UserFitGreen,
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "ADMIN",
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(
                        horizontal = 10.dp,
                        vertical = 5.dp
                    )
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {

            // TOTAL PENGGUNA
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = UserDarkGreen
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = state.usersList.size.toString(),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(Modifier.height(4.dp))

                        Text(
                            text = "Total akun dari database",
                            fontSize = 13.sp,
                            color = Color.White
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                Color.White.copy(alpha = 0.15f),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Group,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // SEARCH
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                },
                placeholder = {
                    Text(
                        "Cari nama atau email...",
                        fontSize = 13.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Cari",
                        tint = UserFitGreen
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        TextButton(
                            onClick = {
                                searchQuery = ""
                            }
                        ) {
                            Text("Hapus")
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(Modifier.height(12.dp))

            // HEADER DAFTAR
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Daftar Akun",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B)
                )

                IconButton(
                    onClick = {
                        viewModel.loadUsersList()
                    },
                    enabled = !state.isLoading
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Muat ulang",
                        tint = UserFitGreen
                    )
                }
            }

            // LOADING
            if (state.isLoading) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = UserFitGreen
                )
            }

            // ERROR
            if (!state.message.isNullOrBlank()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFEBEE)
                    )
                ) {
                    Text(
                        text = state.message.orEmpty(),
                        color = Color(0xFFB71C1C),
                        modifier = Modifier.padding(12.dp),
                        fontSize = 13.sp
                    )
                }
            }

            // LIST PENGGUNA
            when {
                state.isLoading && state.usersList.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = UserFitGreen
                        )
                    }
                }

                !state.isLoading &&
                        state.usersList.isEmpty() &&
                        state.message.isNullOrBlank() -> {

                    EmptyUserState(
                        message = "Belum ada akun pengguna terdaftar."
                    )
                }

                !state.isLoading &&
                        filteredUsers.isEmpty() &&
                        state.usersList.isNotEmpty() -> {

                    EmptyUserState(
                        message = "Pengguna tidak ditemukan."
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(
                            top = 8.dp,
                            bottom = 24.dp
                        )
                    ) {
                        items(
                            items = filteredUsers,
                            key = { it.idUser }
                        ) { user ->
                            UserCardItem(user)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyUserState(
    message: String
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Outlined.Group,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(48.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = message,
                fontWeight = FontWeight.SemiBold,
                color = Color.Gray
            )
        }
    }
}

@Composable
private fun UserCardItem(
    user: User
) {
    val isAdmin = user.role.equals(
        "admin",
        ignoreCase = true
    )

    val roleBackground = if (isAdmin) {
        UserFitGreen
    } else {
        UserLightGreen
    }

    val roleTextColor = if (isAdmin) {
        Color.White
    } else {
        UserFitGreen
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // AVATAR
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(
                        UserLightGreen,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = user.nama
                        .trim()
                        .firstOrNull()
                        ?.uppercase()
                        ?: "?",
                    color = UserFitGreen,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.width(12.dp))

            // USER INFORMATION
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = user.nama,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color(0xFF1E293B)
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = user.email,
                    fontSize = 12.sp,
                    color = Color.Gray
                )

                Spacer(Modifier.height(7.dp))

                Surface(
                    color = roleBackground,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = user.role.uppercase(),
                        color = roleTextColor,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(
                            horizontal = 9.dp,
                            vertical = 4.dp
                        )
                    )
                }
            }

            // USER ID
            Text(
                text = "#${user.idUser}",
                color = Color.Gray,
                fontSize = 11.sp
            )
        }
    }
}