package com.example.fittrack.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.fittrack.data.model.User
import com.example.fittrack.viewmodel.ActivityViewModel
import java.io.File

private val FitGreen = Color(0xFF238B65)
private val FitBackground = Color(0xFFF6F8F6)
private val LightGreenBg = Color(0xFFE8F5E9)

@Composable
fun HomeScreen(
    user: User?,
    activityViewModel: ActivityViewModel? = null,
    onLogout: () -> Unit,
    onOpenActivities: () -> Unit,
    onOpenSchedules: () -> Unit,
    onOpenTargets: () -> Unit,
    onOpenStatistics: () -> Unit,
    onOpenProfile: () -> Unit
) {
    LaunchedEffect(Unit) {
        activityViewModel?.loadData()
    }

    val activities =
        activityViewModel?.uiState?.activities ?: emptyList()

    val totalActivitiesCount = activities.size
    val totalDurationMinutes = activities.sumOf { it.durasiMenit }

    val targetWeeklyMinutes = 150

    val targetProgressPercent =
        if (targetWeeklyMinutes > 0) {
            ((totalDurationMinutes.toFloat() /
                    targetWeeklyMinutes) * 100)
                .toInt()
                .coerceAtMost(100)
        } else 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "FitTrack",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = FitGreen
                )

                Text(
                    "Your daily fitness companion",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(LightGreenBg, CircleShape)
                    .clickable(onClick = onOpenProfile),
                contentAlignment = Alignment.Center
            ) {
                val photoPath = user?.fotoPath
                val photoFile = if (!photoPath.isNullOrBlank()) File(photoPath) else null

                if (photoFile != null && photoFile.exists()) {
                    AsyncImage(
                        model = photoFile,
                        contentDescription = "Foto Profil",
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else if (!photoPath.isNullOrBlank()) {
                    AsyncImage(
                        model = photoPath,
                        contentDescription = "Foto Profil",
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Text(
                        user?.nama?.take(1)?.uppercase() ?: "P",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = FitGreen
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = FitGreen
            )
        ) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    "Halo, ${user?.nama ?: "Pengguna"}!",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    "Siap menjalani aktivitas sehat hari ini?",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            "Ringkasan Aktivitas",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A1A)
        )

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SummaryCard(
                title = "Total Aktivitas",
                value = "$totalActivitiesCount",
                unit = "kegiatan",
                icon = Icons.Outlined.FitnessCenter,
                modifier = Modifier.weight(1f)
            )

            SummaryCard(
                title = "Durasi Olahraga",
                value = "$totalDurationMinutes",
                unit = "menit",
                icon = Icons.Outlined.Timer,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(12.dp))

        SummaryCard(
            title = "Target Olahraga",
            value = "$targetProgressPercent%",
            unit = "dari target mingguan 150 menit",
            icon = Icons.Outlined.EmojiEvents,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        Text(
            "Menu Utama",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A1A)
        )

        Spacer(Modifier.height(12.dp))

        FeatureCard(
            title = "Aktivitas Olahraga",
            description = "Catat dan kelola aktivitas olahraga harian.",
            icon = Icons.Outlined.FitnessCenter,
            onClick = onOpenActivities
        )

        FeatureCard(
            title = "Jadwal Olahraga",
            description = "Atur jadwal olahraga agar lebih teratur.",
            icon = Icons.Outlined.CalendarToday,
            onClick = onOpenSchedules
        )

        FeatureCard(
            title = "Riwayat Aktivitas",
            description = "Lihat catatan aktivitas olahraga sebelumnya.",
            icon = Icons.Outlined.History,
            onClick = onOpenActivities
        )

        FeatureCard(
            title = "Target Olahraga",
            description = "Buat dan pantau target kebugaranmu.",
            icon = Icons.Outlined.EmojiEvents,
            onClick = onOpenTargets
        )

        FeatureCard(
            title = "Statistik",
            description = "Pantau perkembangan aktivitas olahragamu.",
            icon = Icons.Outlined.BarChart,
            onClick = onOpenStatistics
        )

        FeatureCard(
            title = "Profil",
            description = user?.email ?: "Kelola informasi akunmu.",
            icon = Icons.Outlined.Person,
            onClick = onOpenProfile
        )

        Spacer(Modifier.height(28.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD32F2F)
            )
        ) {
            Icon(
                Icons.Outlined.Logout,
                contentDescription = "Logout",
                tint = Color.White
            )

            Spacer(Modifier.width(8.dp))

            Text(
                "Logout",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(Modifier.height(40.dp))
    }
}

@Composable
private fun SummaryCard(
    title: String,
    value: String,
    unit: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    title,
                    fontSize = 13.sp,
                    color = Color.Gray
                )

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(LightGreenBg, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        icon,
                        contentDescription = null,
                        tint = FitGreen,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                value,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = FitGreen
            )

            Text(unit, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
private fun FeatureCard(
    title: String,
    description: String,
    icon: ImageVector,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
            .then(
                if (onClick != null) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                }
            ),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        LightGreenBg,
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = FitGreen,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(Modifier.width(14.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF1A1A1A)
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    description,
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }

            if (onClick != null) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowForwardIos,
                    contentDescription = null,
                    tint = Color.LightGray,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}
