package com.example.fittrack.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.data.model.User
import com.example.fittrack.viewmodel.ActivityViewModel

private val FitGreen = Color(0xFF238B65)
private val FitBackground = Color(0xFFF6F8F6)
private val LightGreenBg = Color(0xFFE8F5E9)

@Composable
fun HomeScreen(
    user: User?,
    activityViewModel: ActivityViewModel? = null,
    onLogout: () -> Unit,
    onOpenActivities: () -> Unit,
    onOpenSchedules: () -> Unit
) {
    LaunchedEffect(Unit) {
        activityViewModel?.loadData()
    }

    val activities = activityViewModel?.uiState?.activities ?: emptyList()
    val totalActivitiesCount = activities.size
    val totalDurationMinutes = activities.sumOf { it.durasiMenit }
    val targetWeeklyMinutes = 150
    val targetProgressPercent = if (targetWeeklyMinutes > 0) {
        ((totalDurationMinutes.toFloat() / targetWeeklyMinutes) * 100).toInt().coerceAtMost(100)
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
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "FitTrack",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = FitGreen
                )
                Text(
                    text = "Your daily fitness companion",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(LightGreenBg, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = user?.nama?.take(1)?.uppercase() ?: "P",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = FitGreen
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Greeting Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = FitGreen)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Halo, ${user?.nama ?: "Pengguna"}!",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Siap menjalani aktivitas sehat hari ini?",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Summary Section
        Text(
            text = "Ringkasan Aktivitas",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A1A)
        )

        Spacer(modifier = Modifier.height(12.dp))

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

        Spacer(modifier = Modifier.height(12.dp))

        SummaryCard(
            title = "Target Olahraga",
            value = "$targetProgressPercent%",
            unit = "progres target (dari 150 menit)",
            icon = Icons.Outlined.EmojiEvents,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Main Menu Section
        Text(
            text = "Menu Utama",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A1A)
        )

        Spacer(modifier = Modifier.height(12.dp))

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
            onClick = onOpenActivities
        )

        FeatureCard(
            title = "Statistik",
            description = "Pantau perkembangan aktivitas olahragamu.",
            icon = Icons.Outlined.BarChart,
            onClick = onOpenActivities
        )

        FeatureCard(
            title = "Profil",
            description = user?.email ?: "Kelola informasi akunmu.",
            icon = Icons.Outlined.Person
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Logout Button
        Button(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
        ) {
            Icon(
                imageVector = Icons.Outlined.Logout,
                contentDescription = "Logout",
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Logout",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(modifier = Modifier.height(40.dp))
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
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, fontSize = 13.sp, color = Color.Gray)

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(LightGreenBg, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = FitGreen,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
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
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(LightGreenBg, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = FitGreen,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF1A1A1A)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = description,
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }

            if (onClick != null) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                    contentDescription = null,
                    tint = Color.LightGray,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}
