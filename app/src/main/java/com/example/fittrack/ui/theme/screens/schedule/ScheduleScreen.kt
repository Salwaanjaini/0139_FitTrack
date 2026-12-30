package com.example.fittrack.ui.screens.schedule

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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Pool
import androidx.compose.material.icons.filled.SportsBasketball
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.data.model.ScheduleItem
import com.example.fittrack.data.model.ScheduleRequest
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.utils.DateUtils
import com.example.fittrack.viewmodel.ScheduleViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

private val FitGreen = Color(0xFF238B65)
private val FitBackground = Color(0xFFF6F8F6)
private val LightGreenBg = Color(0xFFE8F5E9)

@Composable
fun ScheduleScreen(
    viewModel: ScheduleViewModel,
    onBack: () -> Unit
) {
    val state = viewModel.uiState

    var showForm by remember { mutableStateOf(false) }
    var editingSchedule by remember { mutableStateOf<ScheduleItem?>(null) }
    var deletingSchedule by remember { mutableStateOf<ScheduleItem?>(null) }

    LaunchedEffect(Unit) {
        viewModel.loadData()
    }

    LaunchedEffect(state.isSuccess, state.message) {
        if (state.isSuccess) {
            showForm = false
            editingSchedule = null
            deletingSchedule = null
            viewModel.clearMessage()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FitBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
                .padding(top = 16.dp, bottom = 90.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Kembali",
                            tint = FitGreen
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Column {
                        Text(
                            text = "FitTrack",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = FitGreen
                        )
                        Text(
                            text = "Jadwal Olahraga",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(LightGreenBg, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.EventAvailable,
                        contentDescription = null,
                        tint = FitGreen,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Banner Total Jadwal
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = FitGreen)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Rencana Latihan",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            text = "${state.schedules.size.toString().padStart(2, '0')} Jadwal Olahraga",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Tetap aktif dan konsisten dengan rutinitasmu!",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Daftar Jadwal",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1A1A)
                )

                Box(
                    modifier = Modifier
                        .background(LightGreenBg, RoundedCornerShape(12.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Minggu ini",
                        fontSize = 12.sp,
                        color = FitGreen,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (state.message.isNotBlank()) {
                Text(
                    text = state.message,
                    color = if (state.isSuccess) FitGreen else MaterialTheme.colorScheme.error,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            if (state.isLoading && state.schedules.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(color = FitGreen)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Memuat jadwal...", color = Color.Gray)
                }
            } else if (state.schedules.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CalendarToday,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Belum ada jadwal olahraga.",
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Gray
                    )
                    Text(
                        text = "Tekan tombol 'Tambah Jadwal' di bawah untuk membuat.",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = state.schedules,
                        key = { it.idJadwal }
                    ) { schedule ->
                        val sportName = state.sports.find {
                            it.idOlahraga == schedule.idOlahraga
                        }?.namaOlahraga ?: "Olahraga #${schedule.idOlahraga}"

                        ScheduleCard(
                            schedule = schedule,
                            sportName = sportName,
                            onDetail = {
                                viewModel.loadDetail(schedule.idJadwal)
                            },
                            onEdit = {
                                viewModel.clearMessage()
                                editingSchedule = schedule
                                showForm = true
                            },
                            onDelete = {
                                deletingSchedule = schedule
                            },
                            onChangeStatus = { newStatus ->
                                viewModel.updateSchedule(
                                    schedule.idJadwal,
                                    ScheduleRequest(
                                        idOlahraga = schedule.idOlahraga,
                                        tanggal = schedule.tanggal,
                                        waktu = schedule.waktu,
                                        status = newStatus
                                    )
                                )
                            }
                        )
                    }
                }
            }
        }

        // Bottom Add Schedule Button with Navigation Bars Padding
        Button(
            onClick = {
                viewModel.clearMessage()
                editingSchedule = null
                showForm = true
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = FitGreen)
        ) {
            Icon(
                imageVector = Icons.Outlined.AddCircleOutline,
                contentDescription = null,
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Tambah Jadwal",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

    if (showForm) {
        ScheduleFormDialog(
            sports = state.sports,
            initialSchedule = editingSchedule,
            isLoading = state.isLoading,
            onDismiss = {
                showForm = false
                editingSchedule = null
            },
            onSave = { request ->
                if (editingSchedule == null) {
                    viewModel.createSchedule(request)
                } else {
                    viewModel.updateSchedule(editingSchedule!!.idJadwal, request)
                }
            }
        )
    }

    state.selectedSchedule?.let { schedule ->
        val sportName = state.sports.find {
            it.idOlahraga == schedule.idOlahraga
        }?.namaOlahraga ?: "Olahraga #${schedule.idOlahraga}"

        ScheduleDetailDialog(
            schedule = schedule,
            sportName = sportName,
            onDismiss = viewModel::clearDetail
        )
    }

    deletingSchedule?.let { schedule ->
        AlertDialog(
            onDismissRequest = { deletingSchedule = null },
            title = { Text("Hapus Jadwal?") },
            text = { Text("Jadwal ini akan dihapus secara permanen.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteSchedule(schedule.idJadwal)
                    }
                ) {
                    Text("Hapus", color = Color.Red, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { deletingSchedule = null }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun ScheduleCard(
    schedule: ScheduleItem,
    sportName: String,
    onDetail: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onChangeStatus: (String) -> Unit
) {
    val statusBg = when (schedule.status.lowercase()) {
        "selesai" -> LightGreenBg
        "dibatalkan" -> Color(0xFFFFEBEE)
        else -> Color(0xFFFFF8E1)
    }

    val statusTextColor = when (schedule.status.lowercase()) {
        "selesai" -> FitGreen
        "dibatalkan" -> Color(0xFFE53935)
        else -> Color(0xFFF57F17)
    }

    var statusMenu by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(LightGreenBg, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = getSportIcon(sportName),
                            contentDescription = null,
                            tint = FitGreen,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = sportName,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1A1A)
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.CalendarToday,
                                contentDescription = null,
                                tint = Color.Gray,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = DateUtils.formatToIndonesianDate(schedule.tanggal),
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.AccessTime,
                                contentDescription = null,
                                tint = Color.Gray,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = DateUtils.formatTimeWithWib(schedule.waktu),
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }

                // Status Badge Chip (clickable to change status)
                Box {
                    Box(
                        modifier = Modifier
                            .background(statusBg, RoundedCornerShape(12.dp))
                            .clickable { statusMenu = true }
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = schedule.status.replaceFirstChar { it.uppercase() },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusTextColor
                        )
                    }

                    DropdownMenu(
                        expanded = statusMenu,
                        onDismissRequest = { statusMenu = false }
                    ) {
                        listOf("terjadwal", "selesai", "dibatalkan").forEach { statusOption ->
                            DropdownMenuItem(
                                text = { Text(statusOption.replaceFirstChar { it.uppercase() }) },
                                onClick = {
                                    statusMenu = false
                                    onChangeStatus(statusOption)
                                }
                            )
                        }
                    }
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(top = 12.dp, bottom = 4.dp),
                color = Color(0xFFF0F0F0)
            )

            // Action Icons Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onDetail) {
                    Icon(
                        imageVector = Icons.Outlined.Visibility,
                        contentDescription = "Detail",
                        tint = FitGreen,
                        modifier = Modifier.size(20.dp)
                    )
                }

                IconButton(onClick = onEdit) {
                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        contentDescription = "Edit",
                        tint = FitGreen,
                        modifier = Modifier.size(20.dp)
                    )
                }

                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Outlined.Delete,
                        contentDescription = "Hapus",
                        tint = Color(0xFFE53935),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ScheduleFormDialog(
    sports: List<SportItem>,
    initialSchedule: ScheduleItem?,
    isLoading: Boolean,
    onDismiss: () -> Unit,
    onSave: (ScheduleRequest) -> Unit
) {
    var selectedSportId by remember(initialSchedule) {
        mutableStateOf(initialSchedule?.idOlahraga)
    }

    var date by remember(initialSchedule) {
        mutableStateOf(initialSchedule?.tanggal ?: "")
    }

    var time by remember(initialSchedule) {
        mutableStateOf(initialSchedule?.waktu?.take(5) ?: "")
    }

    var status by remember(initialSchedule) {
        mutableStateOf(initialSchedule?.status ?: "terjadwal")
    }

    var sportMenu by remember { mutableStateOf(false) }
    var statusMenu by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val selectedSport = sports.find { it.idOlahraga == selectedSportId }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    val todayMillis = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
                        set(Calendar.HOUR_OF_DAY, 0)
                        set(Calendar.MINUTE, 0)
                        set(Calendar.SECOND, 0)
                        set(Calendar.MILLISECOND, 0)
                    }.timeInMillis
                    return utcTimeMillis >= todayMillis
                }
            }
        )

        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                            calendar.timeInMillis = millis
                            date = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
                                timeZone = TimeZone.getTimeZone("UTC")
                            }.format(calendar.time)
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("OK", color = FitGreen, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Batal")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (initialSchedule == null) "Tambah Jadwal" else "Edit Jadwal",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 420.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Jenis Olahraga", fontSize = 13.sp, color = Color.Gray)

                Column {
                    OutlinedButton(
                        onClick = { sportMenu = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(selectedSport?.namaOlahraga ?: "Pilih olahraga")
                    }

                    DropdownMenu(
                        expanded = sportMenu,
                        onDismissRequest = { sportMenu = false }
                    ) {
                        sports.forEach { sport ->
                            DropdownMenuItem(
                                text = { Text(sport.namaOlahraga) },
                                onClick = {
                                    selectedSportId = sport.idOlahraga
                                    sportMenu = false
                                }
                            )
                        }
                    }
                }

                // Date Picker Field (Minimal Hari Ini)
                Column {
                    Text("Tanggal (Minimal Hari Ini)", fontSize = 13.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = if (date.isNotBlank()) DateUtils.formatToIndonesianDate(date) else "",
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDatePicker = true },
                        placeholder = { Text("Pilih tanggal (Hari ini / Besok)") },
                        trailingIcon = {
                            IconButton(onClick = { showDatePicker = true }) {
                                Icon(
                                    imageVector = Icons.Outlined.CalendarToday,
                                    contentDescription = "Pilih tanggal",
                                    tint = FitGreen
                                )
                            }
                        },
                        singleLine = true
                    )
                }

                OutlinedTextField(
                    value = time,
                    onValueChange = { input ->
                        time = input.filter { it.isDigit() || it == ':' }.take(5)
                    },
                    label = { Text("Waktu (HH:mm)") },
                    placeholder = { Text("07:30") },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.AccessTime,
                            contentDescription = null,
                            tint = FitGreen
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Text("Status", fontSize = 13.sp, color = Color.Gray)

                Column {
                    OutlinedButton(
                        onClick = { statusMenu = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(status.replaceFirstChar { it.uppercase() })
                    }

                    DropdownMenu(
                        expanded = statusMenu,
                        onDismissRequest = { statusMenu = false }
                    ) {
                        listOf("terjadwal", "selesai", "dibatalkan").forEach {
                            DropdownMenuItem(
                                text = { Text(it.replaceFirstChar { c -> c.uppercase() }) },
                                onClick = {
                                    status = it
                                    statusMenu = false
                                }
                            )
                        }
                    }
                }

                if (errorMessage.isNotBlank()) {
                    Text(
                        errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = !isLoading,
                onClick = {
                    val validDate = date.matches(Regex("\\d{4}-\\d{2}-\\d{2}"))
                    val validTime = time.matches(Regex("([01]\\d|2[0-3]):[0-5]\\d"))
                    val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Calendar.getInstance().time)

                    errorMessage = when {
                        selectedSportId == null -> "Pilih jenis olahraga."
                        !validDate -> "Pilih tanggal yang valid."
                        date < todayStr -> "Tanggal tidak boleh di hari kemarin (minimal hari ini / besok)."
                        !validTime -> "Waktu harus berformat HH:mm."
                        else -> ""
                    }

                    if (errorMessage.isBlank()) {
                        onSave(
                            ScheduleRequest(
                                idOlahraga = selectedSportId!!,
                                tanggal = date,
                                waktu = if (time.length == 5) "$time:00" else time,
                                status = status
                            )
                        )
                    }
                }
            ) {
                Text(
                    text = if (isLoading) "Menyimpan..." else "Simpan",
                    color = FitGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        }
    )
}

@Composable
private fun ScheduleDetailDialog(
    schedule: ScheduleItem,
    sportName: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.Visibility,
                    contentDescription = null,
                    tint = FitGreen
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Detail Jadwal")
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Olahraga: $sportName", fontWeight = FontWeight.Bold)
                Text("Tanggal: ${DateUtils.formatToIndonesianDate(schedule.tanggal)}")
                Text("Waktu: ${DateUtils.formatTimeWithWib(schedule.waktu)}")
                Text("Status: ${schedule.status.replaceFirstChar { it.uppercase() }}")
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Tutup", color = FitGreen)
            }
        }
    )
}

fun getSportIcon(sportName: String): ImageVector {
    val lower = sportName.lowercase()
    return when {
        lower.contains("lari") || lower.contains("run") || lower.contains("jog") -> Icons.Default.DirectionsRun
        lower.contains("sepeda") || lower.contains("bike") || lower.contains("gowes") -> Icons.Default.DirectionsBike
        lower.contains("gym") || lower.contains("fit") || lower.contains("angkat") -> Icons.Default.FitnessCenter
        lower.contains("renang") || lower.contains("swim") -> Icons.Default.Pool
        lower.contains("basket") || lower.contains("ball") -> Icons.Default.SportsBasketball
        lower.contains("sepak") || lower.contains("futsal") || lower.contains("soccer") -> Icons.Default.SportsSoccer
        lower.contains("jalan") || lower.contains("walk") -> Icons.Default.DirectionsWalk
        else -> Icons.Default.FitnessCenter
    }
}
