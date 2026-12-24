package com.example.fittrack.ui.screens.statistics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.viewmodel.StatisticsViewModel

private val FitGreen = Color(0xFF238B65)
private val FitBackground = Color(0xFFF6F8F6)
private val LightGreenBg = Color(0xFFE8F5E9)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    viewModel: StatisticsViewModel,
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.loadStatistics()
    }

    val state = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Statistik Olahraga",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = FitBackground
                )
            )
        },
        containerColor = FitBackground
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            Text(
                text = "Perkembangan Aktivitas",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1A1A)
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Pantau pencapaian olahraga yang telah kamu catat.",
                fontSize = 13.sp,
                color = Color.Gray
            )

            Spacer(Modifier.height(20.dp))

            if (state.isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(40.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = FitGreen)
                }
            } else if (state.message != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = state.message,
                            color = Color.Red
                        )

                        Spacer(Modifier.height(12.dp))

                        Button(
                            onClick = {
                                viewModel.loadStatistics()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = FitGreen
                            )
                        ) {
                            Text("Coba Lagi")
                        }
                    }
                }
            } else {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatisticCard(
                        title = "Total Aktivitas",
                        value = state.totalActivities.toString(),
                        unit = "kegiatan",
                        icon = {
                            Icon(
                                Icons.Outlined.FitnessCenter,
                                contentDescription = null,
                                tint = FitGreen
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )

                    StatisticCard(
                        title = "Total Durasi",
                        value = state.totalDuration.toString(),
                        unit = "menit",
                        icon = {
                            Icon(
                                Icons.Outlined.Timer,
                                contentDescription = null,
                                tint = FitGreen
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(Modifier.height(12.dp))

                StatisticCard(
                    title = "Rata-rata Durasi",
                    value = state.averageDuration.toString(),
                    unit = "menit per aktivitas",
                    icon = {
                        Icon(
                            Icons.Outlined.TrendingUp,
                            contentDescription = null,
                            tint = FitGreen
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(24.dp))

                Text(
                    text = "Aktivitas Berdasarkan Olahraga",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                if (state.sportStatistics.isEmpty()) {
                    EmptyStatistic()
                } else {
                    state.sportStatistics.forEach { item ->
                        StatisticProgressItem(
                            title = item.namaOlahraga,
                            subtitle = "${item.jumlahAktivitas} aktivitas • ${item.totalDurasi} menit",
                            value = item.jumlahAktivitas.toFloat() /
                                    state.totalActivities.coerceAtLeast(1)
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                Text(
                    text = "Aktivitas Berdasarkan Intensitas",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                if (state.intensityStatistics.isEmpty()) {
                    EmptyStatistic()
                } else {
                    state.intensityStatistics.forEach { item ->
                        StatisticProgressItem(
                            title = item.intensitas,
                            subtitle = "${item.jumlahAktivitas} aktivitas",
                            value = item.jumlahAktivitas.toFloat() /
                                    state.totalActivities.coerceAtLeast(1)
                        )
                    }
                }
            }

            Spacer(Modifier.height(30.dp))
        }
    }
}

@Composable
private fun StatisticCard(
    title: String,
    value: String,
    unit: String,
    icon: @Composable () -> Unit,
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
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(
                        LightGreenBg,
                        RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                icon()
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = title,
                fontSize = 13.sp,
                color = Color.Gray
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = value,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = FitGreen
            )

            Text(
                text = unit,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
private fun StatisticProgressItem(
    title: String,
    subtitle: String,
    value: Float
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = title,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "${(value * 100).toInt()}%",
                    color = FitGreen,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { value.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = FitGreen,
                trackColor = LightGreenBg
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
private fun EmptyStatistic() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Text(
            text = "Belum ada data aktivitas untuk ditampilkan.",
            modifier = Modifier.padding(18.dp),
            color = Color.Gray,
            fontSize = 13.sp
        )
    }
}