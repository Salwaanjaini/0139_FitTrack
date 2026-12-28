package com.example.fittrack.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.data.model.User

// Exact Color Scheme from SRS Wireframe
private val DarkGreenBanner = Color(0xFF155E44)
private val BadgeGreen = Color(0xFF10B981)
private val LightMintBg = Color(0xFFE6F4EA)
private val LightPurpleBg = Color(0xFFF0EDF9)
private val TextPurple = Color(0xFF6B46C1)
private val BackgroundColor = Color(0xFFF8FAFC)
private val TextDark = Color(0xFF1E293B)

@Composable
fun AdminHomeScreen(
    user: User?,
    onLogout: () -> Unit,
    onOpenActivities: (() -> Unit)? = null,
    onOpenSchedules: (() -> Unit)? = null,
    onOpenProfile: (() -> Unit)? = null,
    onOpenUsersManagement: (() -> Unit)? = null,
    sportsCount: Int = 0,
    usersCount: Int = 4
) {
    var showLogoutDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Top Banner SRS Design
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DarkGreenBanner),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "FITTRACK",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Surface(
                        color = BadgeGreen,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "ADMIN",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Dashboard Admin",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Kelola dan pantau sistem FitTrack.",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Summary Cards (Pengguna & Olahraga) SRS Design
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Card Pengguna
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onOpenUsersManagement?.invoke() },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = LightMintBg),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Icon(
                        imageVector = Icons.Outlined.Group,
                        contentDescription = null,
                        tint = DarkGreenBanner,
                        modifier = Modifier.size(24.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Pengguna",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextDark
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "$usersCount",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkGreenBanner
                    )
                }
            }

            // Card Olahraga
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onOpenSchedules?.invoke() },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = LightPurpleBg),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Icon(
                        imageVector = Icons.Outlined.ShowChart,
                        contentDescription = null,
                        tint = TextPurple,
                        modifier = Modifier.size(24.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Olahraga",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextDark
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "$sportsCount",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPurple
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Menu Pengelolaan Section Header SRS Design
        Text(
            text = "Menu Pengelolaan",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Menu Items List SRS Design
        SrsMenuItem(
            icon = Icons.Outlined.Folder,
            title = "Kelola Kategori Olahraga",
            onClick = onOpenActivities
        )

        SrsMenuItem(
            icon = Icons.Outlined.ShowChart,
            title = "Kelola Data Olahraga",
            onClick = onOpenSchedules
        )

        SrsMenuItem(
            icon = Icons.Outlined.Group,
            title = "Kelola Pengguna",
            onClick = onOpenUsersManagement
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Tombol Keluar Utama
        Button(
            onClick = { showLogoutDialog = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
        ) {
            Icon(
                Icons.Outlined.Logout,
                contentDescription = "Keluar",
                tint = Color.White
            )

            Spacer(Modifier.width(8.dp))

            Text(
                text = "Keluar",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = {
                Text("Konfirmasi Keluar", fontWeight = FontWeight.Bold)
            },
            text = {
                Text("Apakah Anda yakin ingin keluar dari akun ini?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    }
                ) {
                    Text(
                        text = "Keluar",
                        color = Color(0xFFD32F2F),
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun SrsMenuItem(
    icon: ImageVector,
    title: String,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
            .then(
                if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = DarkGreenBanner,
                modifier = Modifier.size(22.dp)
            )

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )
        }
    }
}
