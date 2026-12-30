
package com.example.fittrack.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.data.model.ActivityItem
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.model.TargetItem
import com.example.fittrack.data.model.User
import com.example.fittrack.viewmodel.ActivityViewModel
import com.example.fittrack.viewmodel.TargetViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

// ==========================================
// COLOR PALETTE
// ==========================================

private val PrimaryGreen = Color(0xFF176B4D)
private val DarkGreen = Color(0xFF104C38)
private val MintGreen = Color(0xFFE7F4ED)
private val BackgroundColor = Color(0xFFF7F9F7)
private val TextDark = Color(0xFF1B3027)
private val TextGray = Color(0xFF829087)
private val Orange = Color(0xFFE99A43)
private val LightOrange = Color(0xFFFFF3E5)
private val BorderColor = Color(0xFFE8EEE9)

// ==========================================
// DATE HELPERS
// ==========================================

private fun parseDate(value: String): Date? {
    val formats = listOf(
        "yy-MM-dd",
        "yyyy-MM-dd",
        "dd-MM-yyyy",
        "dd-MM-yy",
        "yyyy/MM/dd",
        "dd/MM/yyyy"
    )

    for (pattern in formats) {
        try {
            val formatter = SimpleDateFormat(
                pattern,
                Locale.getDefault()
            ).apply {
                isLenient = false
            }

            val parsed = formatter.parse(value.trim())
            if (parsed != null) return parsed
        } catch (_: Exception) {
            // Mencoba format berikutnya.
        }
    }

    return null
}

private fun startOfDay(date: Date): Calendar {
    return Calendar.getInstance().apply {
        time = date
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
}

private fun isSameDay(first: Date, second: Date): Boolean {
    val a = startOfDay(first)
    val b = startOfDay(second)

    return a.get(Calendar.YEAR) == b.get(Calendar.YEAR) &&
            a.get(Calendar.DAY_OF_YEAR) == b.get(Calendar.DAY_OF_YEAR)
}

private fun isSameMonth(first: Date, second: Date): Boolean {
    val a = startOfDay(first)
    val b = startOfDay(second)

    return a.get(Calendar.YEAR) == b.get(Calendar.YEAR) &&
            a.get(Calendar.MONTH) == b.get(Calendar.MONTH)
}

private fun isSameWeek(first: Date, second: Date): Boolean {
    val a = startOfDay(first)
    val b = startOfDay(second)

    a.firstDayOfWeek = Calendar.MONDAY
    b.firstDayOfWeek = Calendar.MONDAY

    return a.get(Calendar.YEAR) == b.get(Calendar.YEAR) &&
            a.get(Calendar.WEEK_OF_YEAR) == b.get(Calendar.WEEK_OF_YEAR)
}

private fun formatDuration(minutes: Int): String {
    val hours = minutes / 60
    val remainingMinutes = minutes % 60

    return when {
        hours > 0 && remainingMinutes > 0 ->
            "${hours} jam ${remainingMinutes} menit"
        hours > 0 ->
            "$hours jam"
        else ->
            "$remainingMinutes menit"
    }
}

// ==========================================
// HOME SCREEN
// ==========================================

@Composable
fun HomeScreen(
    user: User?,
    activityViewModel: ActivityViewModel,
    targetViewModel: TargetViewModel,
    onLogout: () -> Unit,
    onOpenActivities: () -> Unit,
    onOpenSchedules: () -> Unit,
    onOpenTargets: () -> Unit,
    onOpenStatistics: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenHistory: () -> Unit
) {
    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        activityViewModel.loadData()
        targetViewModel.loadData()
    }

    val activities = activityViewModel.uiState.activities
    val sports = activityViewModel.uiState.sports
    val targets = targetViewModel.uiState.targets

    val today = Date()

    val todayActivities = remember(activities) {
        activities.filter {
            val date = parseDate(it.tanggal)
            date != null && isSameDay(date, today)
        }
    }

    val dailyTotalActivities = todayActivities.size
    val dailyTotalDuration = todayActivities.sumOf {
        it.durasiMenit
    }
    val dailyAverageDuration =
        if (dailyTotalActivities > 0) {
            dailyTotalDuration / dailyTotalActivities
        } else {
            0
        }

    // Progres keseluruhan.
    val totalActivities = activities.size
    val totalDuration = activities.sumOf {
        it.durasiMenit
    }
    val averageDuration =
        if (totalActivities > 0) {
            totalDuration / totalActivities
        } else {
            0
        }

    val currentDate = remember {
        SimpleDateFormat(
            "EEEE, dd MMMM yyyy",
            Locale("id", "ID")
        ).format(Date())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp)
            .padding(bottom = 24.dp)
    ) {

        // HEADER

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp, bottom = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "FITTRACK",
                    color = PrimaryGreen,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                )

                Text(
                    text = "YOUR FITNESS COMPANION",
                    color = TextGray,
                    fontSize = 9.sp,
                    letterSpacing = 1.2.sp
                )
            }

            Surface(
                modifier = Modifier
                    .size(44.dp)
                    .clickable(onClick = onOpenProfile),
                shape = CircleShape,
                color = MintGreen
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = "Profil",
                        tint = PrimaryGreen,
                        modifier = Modifier.size(25.dp)
                    )
                }
            }
        }

        // GREETING

        Column(
            modifier = Modifier.padding(bottom = 20.dp)
        ) {
            Text(
                text = "Halo, ${user?.nama ?: "Pengguna"}!",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "Siap meningkatkan kebugaran hari ini?",
                fontSize = 13.sp,
                color = TextGray
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = currentDate,
                fontSize = 12.sp,
                color = PrimaryGreen,
                fontWeight = FontWeight.SemiBold
            )
        }

        // MAIN ACTION CARD

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = DarkGreen
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "LET'S GET MOVING!",
                        color = Color(0xFFB8E6CC),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Mulai aktivitas\nolahragamu",
                        color = Color.White,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 28.sp
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Surface(
                        modifier = Modifier.clickable(
                            onClick = onOpenActivities
                        ),
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White
                    ) {
                        Row(
                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 9.dp
                            ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.AddCircleOutline,
                                contentDescription = null,
                                tint = DarkGreen,
                                modifier = Modifier.size(17.dp)
                            )

                            Spacer(modifier = Modifier.width(7.dp))

                            Text(
                                text = "Catat Aktivitas",
                                color = DarkGreen,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Surface(
                    modifier = Modifier.size(76.dp),
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.12f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.FitnessCenter,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(43.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        // DAILY SUMMARY

        SectionHeader(
            title = "Daily Summary",
            subtitle = "Ringkasan aktivitasmu hari ini"
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatisticCard(
                modifier = Modifier.weight(1f),
                title = "Aktivitas",
                value = dailyTotalActivities.toString(),
                unit = "Kegiatan",
                icon = Icons.Outlined.FitnessCenter,
                iconColor = PrimaryGreen,
                background = MintGreen
            )

            StatisticCard(
                modifier = Modifier.weight(1f),
                title = "Durasi",
                value = dailyTotalDuration.toString(),
                unit = "Menit",
                icon = Icons.Outlined.AccessTime,
                iconColor = Orange,
                background = LightOrange
            )

            StatisticCard(
                modifier = Modifier.weight(1f),
                title = "Rata-rata",
                value = dailyAverageDuration.toString(),
                unit = "Menit",
                icon = Icons.Outlined.BarChart,
                iconColor = Color(0xFF6485B5),
                background = Color(0xFFEDF2FA)
            )
        }

        Spacer(modifier = Modifier.height(26.dp))

        // OVERALL PROGRESS

        SectionHeader(
            title = "Your Progress",
            subtitle = "Perkembangan seluruh aktivitasmu"
        )

        Spacer(modifier = Modifier.height(13.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(1.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Total aktivitas tercatat",
                            fontSize = 12.sp,
                            color = TextGray
                        )

                        Spacer(modifier = Modifier.height(5.dp))

                        Text(
                            text = "$totalActivities Aktivitas",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkGreen
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MintGreen
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.EmojiEvents,
                            contentDescription = null,
                            tint = PrimaryGreen,
                            modifier = Modifier
                                .padding(12.dp)
                                .size(25.dp)
                        )
                    }
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 15.dp),
                    color = BorderColor
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ProgressInfo(
                        title = "Total Durasi",
                        value = formatDuration(totalDuration)
                    )

                    ProgressInfo(
                        title = "Rata-rata",
                        value = "$averageDuration menit"
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(26.dp))

        // STATISTICS PERIOD FILTER

        SectionHeader(
            title = "Activity Statistics",
            subtitle = "Pantau aktivitas berdasarkan periode"
        )

        Spacer(modifier = Modifier.height(14.dp))

        var selectedPeriod by remember {
            mutableStateOf("Mingguan")
        }

        val filteredActivities = remember(
            activities,
            selectedPeriod
        ) {
            activities.filter { activity ->
                val date = parseDate(activity.tanggal)
                    ?: return@filter false

                when (selectedPeriod) {
                    "Harian" -> isSameDay(date, today)
                    "Mingguan" -> isSameWeek(date, today)
                    "Bulanan" -> isSameMonth(date, today)
                    else -> false
                }
            }
        }

        val periodDuration = filteredActivities.sumOf {
            it.durasiMenit
        }

        val periodAverage =
            if (filteredActivities.isNotEmpty()) {
                periodDuration / filteredActivities.size
            } else {
                0
            }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(1.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf("Harian", "Mingguan", "Bulanan").forEach { period ->
                        val selected = selectedPeriod == period

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    selectedPeriod = period
                                },
                            shape = RoundedCornerShape(10.dp),
                            color = if (selected) {
                                PrimaryGreen
                            } else {
                                BackgroundColor
                            }
                        ) {
                            Text(
                                text = period,
                                modifier = Modifier.padding(
                                    horizontal = 5.dp,
                                    vertical = 10.dp
                                ),
                                color = if (selected) {
                                    Color.White
                                } else {
                                    TextGray
                                },
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    PeriodStatistic(
                        title = "Aktivitas",
                        value = "${filteredActivities.size}"
                    )

                    PeriodStatistic(
                        title = "Total durasi",
                        value = "$periodDuration menit"
                    )

                    PeriodStatistic(
                        title = "Rata-rata",
                        value = "$periodAverage menit"
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                HorizontalDivider(color = BorderColor)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = when (selectedPeriod) {
                        "Harian" -> "Data aktivitas hari ini"
                        "Mingguan" -> "Data aktivitas minggu ini"
                        else -> "Data aktivitas bulan ini"
                    },
                    fontSize = 11.sp,
                    color = TextGray
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = if (filteredActivities.isEmpty()) {
                        "Belum ada aktivitas pada periode ini."
                    } else {
                        "Kamu sudah mencatat ${filteredActivities.size} aktivitas."
                    },
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextDark
                )
            }
        }

        Spacer(modifier = Modifier.height(26.dp))

        // WEEKLY CHART

        SectionHeader(
            title = "Weekly Progress",
            subtitle = "Durasi olahraga selama satu minggu"
        )

        Spacer(modifier = Modifier.height(14.dp))

        WeeklyActivityChart(
            activities = activities
        )

        Spacer(modifier = Modifier.height(26.dp))

        // TARGET PROGRESS

        SectionHeader(
            title = "Target Progress",
            subtitle = "Pantau pencapaian target olahragamu"
        )

        Spacer(modifier = Modifier.height(14.dp))

        TargetProgressSection(
            targets = targets,
            activities = activities,
            onOpenTargets = onOpenTargets
        )

        Spacer(modifier = Modifier.height(26.dp))

        // EXPLORE FITTRACK

        SectionHeader(
            title = "Explore FitTrack",
            subtitle = "Kelola aktivitas kebugaranmu"
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickMenuCard(
                modifier = Modifier.weight(1f),
                title = "Jadwal Olahraga",
                description = "Atur jadwal latihan",
                icon = Icons.Outlined.CalendarToday,
                onClick = onOpenSchedules
            )

            QuickMenuCard(
                modifier = Modifier.weight(1f),
                title = "Target Olahraga",
                description = "Pantau targetmu",
                icon = Icons.Outlined.EmojiEvents,
                onClick = onOpenTargets
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickMenuCard(
                modifier = Modifier.weight(1f),
                title = "Statistik",
                description = "Lihat perkembangan",
                icon = Icons.Outlined.BarChart,
                onClick = onOpenStatistics
            )

            QuickMenuCard(
                modifier = Modifier.weight(1f),
                title = "Riwayat",
                description = "Aktivitas sebelumnya",
                icon = Icons.Outlined.History,
                onClick = onOpenHistory
            )
        }

        Spacer(modifier = Modifier.height(26.dp))

        // PERSONALIZED RECOMMENDATIONS

        SectionHeader(
            title = "Recommended For You",
            subtitle = "Pilihan berdasarkan riwayat olahragamu"
        )

        Spacer(modifier = Modifier.height(14.dp))

        RecommendedSports(
            sports = sports,
            activities = activities,
            onClick = onOpenActivities
        )

        Spacer(modifier = Modifier.height(24.dp))

        // LOGOUT

        OutlinedButton(
            onClick = {
                showLogoutDialog = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFFD44848)
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.Logout,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(9.dp))

            Text(
                text = "Keluar dari Akun",
                fontWeight = FontWeight.SemiBold
            )
        }
    }

    // LOGOUT DIALOG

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
                    text = "Apakah Anda yakin ingin keluar dari akun ini?"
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
                        color = Color(0xFFD44848),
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
                    Text("Batal")
                }
            }
        )
    }
}

// ==========================================
// SECTION HEADER
// ==========================================

@Composable
private fun SectionHeader(
    title: String,
    subtitle: String
) {
    Column {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )

        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = subtitle,
            fontSize = 12.sp,
            color = TextGray
        )
    }
}

// ==========================================
// STATISTIC CARD
// ==========================================

@Composable
private fun StatisticCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    unit: String,
    icon: ImageVector,
    iconColor: Color,
    background: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(
            containerColor = background
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(23.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = title,
                fontSize = 11.sp,
                color = TextDark,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = value,
                fontSize = 23.sp,
                color = iconColor,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )

            Text(
                text = unit,
                fontSize = 10.sp,
                color = TextGray
            )
        }
    }
}

// ==========================================
// PROGRESS INFORMATION
// ==========================================

@Composable
private fun ProgressInfo(
    title: String,
    value: String
) {
    Column {
        Text(
            text = title,
            fontSize = 11.sp,
            color = TextGray
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryGreen
        )
    }
}

// ==========================================
// PERIOD STATISTIC
// ==========================================

@Composable
private fun PeriodStatistic(
    title: String,
    value: String
) {
    Column {
        Text(
            text = title,
            fontSize = 10.sp,
            color = TextGray
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryGreen
        )
    }
}

// ==========================================
// WEEKLY ACTIVITY CHART
// ==========================================

@Composable
private fun WeeklyActivityChart(
    activities: List<ActivityItem>
) {
    val monday = remember {
        Calendar.getInstance().apply {
            val dayOfWeek = get(Calendar.DAY_OF_WEEK)
            val difference = (dayOfWeek + 5) % 7

            add(Calendar.DAY_OF_MONTH, -difference)

            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
    }

    val weeklyData = remember(activities) {
        val result = MutableList(7) { 0 }

        activities.forEach { activity ->
            val date = parseDate(activity.tanggal)

            if (date != null) {
                val activityCalendar = startOfDay(date)

                val differenceMillis =
                    activityCalendar.timeInMillis -
                            monday.timeInMillis

                val dayIndex = (
                        differenceMillis / (24L * 60L * 60L * 1000L)
                        ).toInt()

                if (dayIndex in 0..6) {
                    result[dayIndex] += activity.durasiMenit
                }
            }
        }

        result
    }

    val dayLabels = listOf(
        "Sen", "Sel", "Rab", "Kam",
        "Jum", "Sab", "Min"
    )

    val maxDuration =
        (weeklyData.maxOrNull() ?: 0).coerceAtLeast(1)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = "Total durasi minggu ini",
                fontSize = 12.sp,
                color = TextGray
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "${weeklyData.sum()} menit",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGreen
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                weeklyData.forEachIndexed { index, duration ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        Text(
                            text = duration.toString(),
                            fontSize = 9.sp,
                            color = TextGray,
                            maxLines = 1
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        val barHeight =
                            if (duration > 0) {
                                (
                                        duration.toFloat() /
                                                maxDuration * 85f
                                        ).coerceAtLeast(5f)
                            } else {
                                3f
                            }

                        Box(
                            modifier = Modifier
                                .width(19.dp)
                                .height(barHeight.dp)
                                .clip(
                                    RoundedCornerShape(
                                        topStart = 7.dp,
                                        topEnd = 7.dp
                                    )
                                )
                                .background(
                                    if (duration > 0) {
                                        PrimaryGreen
                                    } else {
                                        MintGreen
                                    }
                                )
                        )

                        Spacer(modifier = Modifier.height(9.dp))

                        Text(
                            text = dayLabels[index],
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextGray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            HorizontalDivider(color = BorderColor)

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Total aktivitas",
                    fontSize = 12.sp,
                    color = TextGray
                )

                Text(
                    text = "${weeklyData.count { it > 0 }} hari aktif",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )
            }
        }
    }
}

// ==========================================
// TARGET PROGRESS
// ==========================================

@Composable
private fun TargetProgressSection(
    targets: List<TargetItem>,
    activities: List<ActivityItem>,
    onOpenTargets: () -> Unit
) {
    if (targets.isEmpty()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onOpenTargets),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "Belum ada target olahraga",
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Buat target untuk mulai memantau progres kebugaranmu.",
                    fontSize = 12.sp,
                    color = TextGray
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Buat Target →",
                    fontSize = 12.sp,
                    color = PrimaryGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    } else {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            targets.take(3).forEach { target ->
                val startDate = parseDate(target.tanggalMulai)
                val endDate = parseDate(target.tanggalSelesai)

                val completedDuration = if (
                    startDate != null && endDate != null
                ) {
                    activities.filter { activity ->
                        val activityDate = parseDate(activity.tanggal)

                        activityDate != null &&
                                !activityDate.before(startDate) &&
                                !activityDate.after(endDate)
                    }.sumOf {
                        it.durasiMenit
                    }
                } else {
                    0
                }

                val targetDuration =
                    target.targetDurasiMenit.coerceAtLeast(0)

                val progress = if (targetDuration > 0) {
                    (completedDuration.toFloat() / targetDuration)
                        .coerceIn(0f, 1f)
                } else {
                    0f
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onOpenTargets),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(17.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = target.namaTarget,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextDark
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "${target.periode} • ${target.status}",
                                    fontSize = 10.sp,
                                    color = TextGray
                                )
                            }

                            Text(
                                text = "${(progress * 100).toInt()}%",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryGreen
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(10.dp)),
                            color = PrimaryGreen,
                            trackColor = MintGreen
                        )

                        Spacer(modifier = Modifier.height(9.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Tercapai: ${completedDuration} menit",
                                fontSize = 10.sp,
                                color = TextGray
                            )

                            Text(
                                text = "Target: ${targetDuration} menit",
                                fontSize = 10.sp,
                                color = TextGray
                            )
                        }

                        if (completedDuration >= targetDuration &&
                            targetDuration > 0
                        ) {
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Target durasi tercapai!",
                                color = PrimaryGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            if (targets.size > 3) {
                Text(
                    text = "Lihat semua target →",
                    modifier = Modifier
                        .align(Alignment.End)
                        .clickable(onClick = onOpenTargets),
                    color = PrimaryGreen,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ==========================================
// QUICK MENU CARD
// ==========================================

@Composable
private fun QuickMenuCard(
    modifier: Modifier = Modifier,
    title: String,
    description: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MintGreen
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier
                        .padding(10.dp)
                        .size(23.dp)
                )
            }

            Spacer(modifier = Modifier.height(13.dp))

            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = description,
                fontSize = 10.sp,
                color = TextGray
            )
        }
    }
}

// ==========================================
// PERSONALIZED RECOMMENDATIONS
// ==========================================

@Composable
private fun RecommendedSports(
    sports: List<SportItem>,
    activities: List<ActivityItem>,
    onClick: () -> Unit
) {
    val activeSports = sports.filter {
        it.status.equals("aktif", ignoreCase = true)
    }

    val activityCounts = activities
        .groupingBy { it.idOlahraga }
        .eachCount()

    val recommendedSports = activeSports
        .sortedWith(
            compareByDescending<SportItem> {
                activityCounts[it.idOlahraga] ?: 0
            }.thenBy {
                it.namaOlahraga
            }
        )
        .take(4)

    if (recommendedSports.isEmpty()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Text(
                text = "Belum ada rekomendasi olahraga tersedia.",
                modifier = Modifier.padding(18.dp),
                color = TextGray,
                fontSize = 13.sp
            )
        }
    } else {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            recommendedSports.chunked(2).forEach { rowSports ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowSports.forEach { sport ->
                        val activityCount =
                            activityCounts[sport.idOlahraga] ?: 0

                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clickable(onClick = onClick),
                            shape = RoundedCornerShape(17.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(1.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(15.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MintGreen
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.FitnessCenter,
                                        contentDescription = null,
                                        tint = PrimaryGreen,
                                        modifier = Modifier
                                            .padding(10.dp)
                                            .size(23.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Text(
                                    text = sport.namaOlahraga,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextDark,
                                    maxLines = 2
                                )

                                Spacer(modifier = Modifier.height(5.dp))

                                Text(
                                    text = sport.deskripsi
                                        ?: "Olahraga untuk kebugaran",
                                    fontSize = 10.sp,
                                    color = TextGray,
                                    maxLines = 2
                                )

                                Spacer(modifier = Modifier.height(9.dp))

                                Text(
                                    text = if (activityCount > 0) {
                                        "Sudah dilakukan $activityCount kali"
                                    } else {
                                        "Coba olahraga ini"
                                    },
                                    fontSize = 10.sp,
                                    color = PrimaryGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    if (rowSports.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
