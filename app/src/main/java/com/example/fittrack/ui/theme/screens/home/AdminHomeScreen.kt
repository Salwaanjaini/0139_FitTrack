
package com.example.fittrack.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Person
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

// ===============================
// FITTRACK ADMIN COLOR PALETTE
// ===============================

private val AdminBackground = Color(0xFFF5F7FA)
private val AdminDark = Color(0xFF172126)
private val AdminDarkGreen = Color(0xFF174D3D)
private val AdminGold = Color(0xFFD8B75A)
private val AdminGoldLight = Color(0xFFFFF8E7)
private val AdminGreenLight = Color(0xFFEAF3EE)
private val AdminPurpleLight = Color(0xFFF0EDFA)
private val AdminText = Color(0xFF202A32)
private val AdminGray = Color(0xFF89939C)
private val AdminRed = Color(0xFFD93636)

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
    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AdminBackground)
            .statusBarsPadding()
    ) {

        // ===============================
        // TOP HEADER
        // ===============================

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = AdminDark,
                    shape = RoundedCornerShape(
                        bottomStart = 24.dp,
                        bottomEnd = 24.dp
                    )
                )
                .padding(
                    horizontal = 22.dp,
                    vertical = 22.dp
                )
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {
                    Text(
                        text = "FITTRACK",
                        color = Color.White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.5.sp
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "ADMINISTRATOR",
                        color = AdminGold,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )
                }

                Surface(
                    modifier = Modifier.clickable {
                        onOpenProfile?.invoke()
                    },
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.12f)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = "Profil Admin",
                        tint = AdminGold,
                        modifier = Modifier
                            .padding(11.dp)
                            .size(23.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(27.dp))

            Text(
                text = "Dashboard",
                color = Color.White,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(7.dp))

            Text(
                text = "Selamat datang, ${user?.nama ?: "Administrator"}",
                color = Color.White.copy(alpha = 0.75f),
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(17.dp))

            Surface(
                color = AdminGold.copy(alpha = 0.16f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "PANEL PENGELOLAAN FITTRACK",
                    color = AdminGold,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.8.sp,
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 8.dp
                    )
                )
            }
        }

        // ===============================
        // DASHBOARD CONTENT
        // ===============================

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 23.dp, bottom = 20.dp)
        ) {

            // SECTION 1
            AdminSectionTitle(
                title = "System Overview",
                subtitle = "Ringkasan data FitTrack"
            )

            Spacer(modifier = Modifier.height(15.dp))

            // STATISTICS GRID
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                AdminStatisticCard(
                    modifier = Modifier.weight(1f),
                    number = usersCount.toString(),
                    title = "Total Pengguna",
                    description = "Pengguna terdaftar",
                    icon = Icons.Outlined.Group,
                    background = AdminGoldLight,
                    accent = AdminGold,
                    onClick = onOpenUsersManagement
                )

                AdminStatisticCard(
                    modifier = Modifier.weight(1f),
                    number = sportsCount.toString(),
                    title = "Data Olahraga",
                    description = "Jenis olahraga",
                    icon = Icons.Outlined.FitnessCenter,
                    background = AdminGreenLight,
                    accent = AdminDarkGreen,
                    onClick = onOpenSchedules
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            // SECTION 2
            AdminSectionTitle(
                title = "Management Report",
                subtitle = "Kelola informasi dan data aplikasi"
            )

            Spacer(modifier = Modifier.height(15.dp))

            // CATEGORY MANAGEMENT
            AdminManagementCard(
                icon = Icons.Outlined.Folder,
                title = "Kategori Olahraga",
                description = "Tambah, ubah, dan hapus kategori olahraga",
                accent = AdminGold,
                onClick = onOpenActivities
            )

            Spacer(modifier = Modifier.height(11.dp))

            // SPORTS MANAGEMENT
            AdminManagementCard(
                icon = Icons.Outlined.ShowChart,
                title = "Data Olahraga",
                description = "Kelola daftar dan informasi olahraga",
                accent = AdminDarkGreen,
                onClick = onOpenSchedules
            )

            Spacer(modifier = Modifier.height(11.dp))

            // USER MANAGEMENT
            AdminManagementCard(
                icon = Icons.Outlined.Group,
                title = "Data Pengguna",
                description = "Lihat dan kelola seluruh pengguna FitTrack",
                accent = Color(0xFF7863B5),
                onClick = onOpenUsersManagement
            )

            Spacer(modifier = Modifier.height(25.dp))

            // SECTION 3
            AdminSectionTitle(
                title = "Account",
                subtitle = "Pengaturan akun administrator"
            )

            Spacer(modifier = Modifier.height(15.dp))

            AdminManagementCard(
                icon = Icons.Outlined.Person,
                title = "Profil Administrator",
                description = "Lihat dan perbarui informasi profil",
                accent = AdminGray,
                onClick = onOpenProfile
            )

            Spacer(modifier = Modifier.height(24.dp))

            // LOGOUT BUTTON
            Button(
                onClick = {
                    showLogoutDialog = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(53.dp),
                shape = RoundedCornerShape(13.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AdminRed
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.Logout,
                    contentDescription = null,
                    tint = Color.White
                )

                Spacer(modifier = Modifier.width(9.dp))

                Text(
                    text = "Keluar dari Dashboard",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "FITTRACK ADMIN PANEL",
                modifier = Modifier.fillMaxWidth(),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                fontSize = 10.sp,
                color = AdminGray,
                letterSpacing = 1.5.sp
            )
        }
    }

    // ===============================
    // LOGOUT CONFIRMATION
    // ===============================

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = {
                showLogoutDialog = false
            },
            title = {
                Text(
                    text = "Konfirmasi Keluar",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "Apakah Anda yakin ingin keluar dari akun administrator?"
                )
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
                        color = AdminRed,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                    }
                ) {
                    Text(
                        text = "Batal",
                        color = AdminGray
                    )
                }
            }
        )
    }
}

// ===============================
// SECTION TITLE
// ===============================

@Composable
private fun AdminSectionTitle(
    title: String,
    subtitle: String
) {
    Column {
        Text(
            text = title,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = AdminText
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = subtitle,
            fontSize = 11.sp,
            color = AdminGray
        )
    }
}

// ===============================
// STATISTIC CARD
// ===============================

@Composable
private fun AdminStatisticCard(
    modifier: Modifier = Modifier,
    number: String,
    title: String,
    description: String,
    icon: ImageVector,
    background: Color,
    accent: Color,
    onClick: (() -> Unit)?
) {
    Card(
        modifier = modifier
            .height(158.dp)
            .clickable(enabled = onClick != null) {
                onClick?.invoke()
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = background
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier
                        .padding(9.dp)
                        .size(22.dp)
                )
            }

            Column {
                Text(
                    text = number,
                    fontSize = 29.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = accent
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = AdminText
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = description,
                    fontSize = 10.sp,
                    color = AdminGray
                )
            }
        }
    }
}

// ===============================
// MANAGEMENT CARD
// ===============================

@Composable
private fun AdminManagementCard(
    icon: ImageVector,
    title: String,
    description: String,
    accent: Color,
    onClick: (() -> Unit)?
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = onClick != null) {
                onClick?.invoke()
            },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 15.dp,
                    vertical = 16.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Surface(
                shape = RoundedCornerShape(11.dp),
                color = accent.copy(alpha = 0.10f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier
                        .padding(11.dp)
                        .size(23.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = AdminText
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = description,
                    fontSize = 10.sp,
                    color = AdminGray
                )
            }

            Text(
                text = "›",
                fontSize = 25.sp,
                fontWeight = FontWeight.Light,
                color = AdminGray
            )
        }
    }
}
