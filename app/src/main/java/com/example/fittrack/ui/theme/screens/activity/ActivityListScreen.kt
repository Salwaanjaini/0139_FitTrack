package com.example.fittrack.ui.screens.activity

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
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Timer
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.data.model.ActivityItem
import com.example.fittrack.data.model.ActivityRequest
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.ui.screens.schedule.getSportIcon
import com.example.fittrack.utils.DateUtils
import com.example.fittrack.viewmodel.ActivityViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

private val FitGreen = Color(0xFF238B65)
private val FitBackground = Color(0xFFF6F8F6)
private val LightGreenBg = Color(0xFFE8F5E9)

private val durationOptions = listOf(
    15 to "15 Menit",
    30 to "30 Menit",
    45 to "45 Menit",
    60 to "1 Jam (60 Menit)",
    90 to "1.5 Jam (90 Menit)",
    120 to "2 Jam (120 Menit)",
    150 to "2.5 Jam (150 Menit)",
    180 to "3 Jam (180 Menit)",
    240 to "4 Jam (240 Menit)"
)

@Composable
fun ActivityListScreen(
    viewModel: ActivityViewModel,
    onBack: () -> Unit
) {
    val state = viewModel.uiState

    var showForm by remember { mutableStateOf(false) }
    var editingActivity by remember { mutableStateOf<ActivityItem?>(null) }
    var deletingActivity by remember { mutableStateOf<ActivityItem?>(null) }

    var searchQuery by remember { mutableStateOf("") }
    var selectedFilterSportId by remember { mutableStateOf<Int?>(null) }
    var filterDropdownExpanded by remember { mutableStateOf(false) }

    val filteredActivities = remember(state.activities, state.sports, searchQuery, selectedFilterSportId) {
        state.activities
            .filter { activity ->
                val sportName = state.sports.find { it.idOlahraga == activity.idOlahraga }?.namaOlahraga ?: ""
                val matchesQuery = searchQuery.isBlank() ||
                        sportName.contains(searchQuery, ignoreCase = true) ||
                        activity.tanggal.contains(searchQuery, ignoreCase = true) ||
                        activity.intensitas.contains(searchQuery, ignoreCase = true)

                val matchesSport = selectedFilterSportId == null || activity.idOlahraga == selectedFilterSportId

                matchesQuery && matchesSport
            }
            .sortedByDescending { it.tanggal }
    }

    LaunchedEffect(Unit) {
        viewModel.loadData()
    }

    LaunchedEffect(state.isSuccess, state.message) {
        if (state.isSuccess) {
            showForm = false
            editingActivity = null
            deletingActivity = null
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
                            text = "Aktivitas Olahraga",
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
                        imageVector = Icons.Outlined.FitnessCenter,
                        contentDescription = null,
                        tint = FitGreen,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Riwayat Aktivitas",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1A1A)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Cari aktivitas / tanggal...", fontSize = 13.sp) },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Cari", tint = FitGreen)
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear")
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )

                Box(modifier = Modifier) {
                    OutlinedButton(
                        onClick = { filterDropdownExpanded = true },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.FilterList, contentDescription = "Filter", tint = FitGreen)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (selectedFilterSportId == null) "Semua" else {
                                state.sports.find { it.idOlahraga == selectedFilterSportId }?.namaOlahraga ?: "Filter"
                            },
                            fontSize = 12.sp,
                            color = FitGreen
                        )
                    }

                    DropdownMenu(
                        expanded = filterDropdownExpanded,
                        onDismissRequest = { filterDropdownExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Semua Olahraga", fontWeight = if (selectedFilterSportId == null) FontWeight.Bold else FontWeight.Normal) },
                            onClick = {
                                selectedFilterSportId = null
                                filterDropdownExpanded = false
                            }
                        )
                        state.sports.forEach { sport ->
                            DropdownMenuItem(
                                text = { Text(sport.namaOlahraga, fontWeight = if (selectedFilterSportId == sport.idOlahraga) FontWeight.Bold else FontWeight.Normal) },
                                onClick = {
                                    selectedFilterSportId = sport.idOlahraga
                                    filterDropdownExpanded = false
                                }
                            )
                        }
                    }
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

            if (state.isLoading && state.activities.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(color = FitGreen)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Memuat aktivitas...", color = Color.Gray)
                }
            } else if (filteredActivities.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.FitnessCenter,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = if (searchQuery.isNotBlank() || selectedFilterSportId != null)
                            "Tidak ada aktivitas yang sesuai dengan filter."
                        else
                            "Belum ada aktivitas olahraga.",
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Gray
                    )
                    Text(
                        text = if (searchQuery.isNotBlank() || selectedFilterSportId != null)
                            "Coba ubah kata kunci pencarian atau reset filter."
                        else
                            "Tekan tombol 'Tambah Aktivitas' di bawah untuk memulai.",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = filteredActivities,
                        key = { it.idAktivitas }
                    ) { activity ->
                        val sportName = state.sports.find {
                            it.idOlahraga == activity.idOlahraga
                        }?.namaOlahraga ?: "Olahraga #${activity.idOlahraga}"

                        ActivityCard(
                            activity = activity,
                            sportName = sportName,
                            onDetail = {
                                viewModel.loadDetail(activity.idAktivitas)
                            },
                            onEdit = {
                                viewModel.clearMessage()
                                editingActivity = activity
                                showForm = true
                            },
                            onDelete = {
                                deletingActivity = activity
                            }
                        )
                    }
                }
            }
        }

        // Bottom Add Activity Button with Navigation Bars Padding
        Button(
            onClick = {
                viewModel.clearMessage()
                editingActivity = null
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
                text = "Tambah Aktivitas",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

    if (showForm) {
        ActivityFormDialog(
            sports = state.sports,
            initialActivity = editingActivity,
            isLoading = state.isLoading,
            onDismiss = {
                showForm = false
                editingActivity = null
            },
            onSave = { request ->
                if (editingActivity == null) {
                    viewModel.createActivity(request)
                } else {
                    viewModel.updateActivity(editingActivity!!.idAktivitas, request)
                }
            }
        )
    }

    state.selectedActivity?.let { activity ->
        val sportName = state.sports.find {
            it.idOlahraga == activity.idOlahraga
        }?.namaOlahraga ?: "Olahraga #${activity.idOlahraga}"

        ActivityDetailDialog(
            activity = activity,
            sportName = sportName,
            onDismiss = viewModel::clearDetail
        )
    }

    deletingActivity?.let { activity ->
        AlertDialog(
            onDismissRequest = { deletingActivity = null },
            title = { Text("Hapus Aktivitas?") },
            text = { Text("Aktivitas ini akan dihapus secara permanen.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteActivity(activity.idAktivitas)
                    }
                ) {
                    Text("Hapus", color = Color.Red, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { deletingActivity = null }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun ActivityCard(
    activity: ActivityItem,
    sportName: String,
    onDetail: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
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
                                text = DateUtils.formatToIndonesianDate(activity.tanggal),
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.Timer,
                                contentDescription = null,
                                tint = Color.Gray,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${activity.durasiMenit} menit • ${activity.intensitas.replaceFirstChar { it.uppercase() }}",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(top = 12.dp, bottom = 4.dp),
                color = Color(0xFFF0F0F0)
            )

            // Action Icons Row (View, Edit, Delete)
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
private fun ActivityFormDialog(
    sports: List<SportItem>,
    initialActivity: ActivityItem?,
    isLoading: Boolean,
    onDismiss: () -> Unit,
    onSave: (ActivityRequest) -> Unit
) {
    var selectedSportId by remember(initialActivity) {
        mutableStateOf(initialActivity?.idOlahraga)
    }

    var date by remember(initialActivity) {
        mutableStateOf(initialActivity?.tanggal ?: "")
    }

    var durationMinutes by remember(initialActivity) {
        mutableStateOf(initialActivity?.durasiMenit ?: 30)
    }

    var intensity by remember(initialActivity) {
        mutableStateOf(initialActivity?.intensitas ?: "sedang")
    }

    var sportMenuExpanded by remember { mutableStateOf(false) }
    var durationMenuExpanded by remember { mutableStateOf(false) }
    var intensityMenuExpanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    var validationMessage by remember { mutableStateOf("") }

    val selectedSport = sports.find { it.idOlahraga == selectedSportId }
    val selectedDurationText = durationOptions.find { it.first == durationMinutes }?.second ?: "$durationMinutes Menit"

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
                text = if (initialActivity == null) "Tambah Aktivitas" else "Edit Aktivitas",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 400.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Jenis Olahraga", fontSize = 13.sp, color = Color.Gray)

                Column {
                    OutlinedButton(
                        onClick = { sportMenuExpanded = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(selectedSport?.namaOlahraga ?: "Pilih olahraga")
                    }

                    DropdownMenu(
                        expanded = sportMenuExpanded,
                        onDismissRequest = { sportMenuExpanded = false }
                    ) {
                        sports.forEach { sport ->
                            DropdownMenuItem(
                                text = { Text(sport.namaOlahraga) },
                                onClick = {
                                    selectedSportId = sport.idOlahraga
                                    sportMenuExpanded = false
                                }
                            )
                        }
                    }
                }

                // Date Picker Field (Minimal Hari Ini / Besok)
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

                // Duration Picker (Pilih Jam / Menit)
                Text("Durasi Waktu / Jam", fontSize = 13.sp, color = Color.Gray)

                Column {
                    OutlinedButton(
                        onClick = { durationMenuExpanded = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Timer,
                            contentDescription = null,
                            tint = FitGreen,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(selectedDurationText)
                    }

                    DropdownMenu(
                        expanded = durationMenuExpanded,
                        onDismissRequest = { durationMenuExpanded = false }
                    ) {
                        durationOptions.forEach { (mins, labelText) ->
                            DropdownMenuItem(
                                text = { Text(labelText) },
                                onClick = {
                                    durationMinutes = mins
                                    durationMenuExpanded = false
                                }
                            )
                        }
                    }
                }

                Text("Intensitas", fontSize = 13.sp, color = Color.Gray)

                Column {
                    OutlinedButton(
                        onClick = { intensityMenuExpanded = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(intensity.replaceFirstChar { it.uppercase() })
                    }

                    DropdownMenu(
                        expanded = intensityMenuExpanded,
                        onDismissRequest = { intensityMenuExpanded = false }
                    ) {
                        listOf("rendah", "sedang", "tinggi").forEach {
                            DropdownMenuItem(
                                text = { Text(it.replaceFirstChar { c -> c.uppercase() }) },
                                onClick = {
                                    intensity = it
                                    intensityMenuExpanded = false
                                }
                            )
                        }
                    }
                }

                if (validationMessage.isNotBlank()) {
                    Text(
                        text = validationMessage,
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
                    val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Calendar.getInstance().time)

                    validationMessage = when {
                        selectedSportId == null -> "Pilih jenis olahraga."
                        date.isBlank() || !date.matches(Regex("\\d{4}-\\d{2}-\\d{2}")) -> "Pilih tanggal yang valid."
                        date < todayStr -> "Tanggal tidak boleh di hari kemarin (minimal hari ini / besok)."
                        durationMinutes <= 0 -> "Pilih durasi waktu yang valid."
                        else -> ""
                    }

                    if (validationMessage.isBlank()) {
                        onSave(
                            ActivityRequest(
                                idOlahraga = selectedSportId!!,
                                tanggal = date,
                                durasiMenit = durationMinutes,
                                intensitas = intensity,
                                catatan = ""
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
private fun ActivityDetailDialog(
    activity: ActivityItem,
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
                Text("Detail Aktivitas")
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Olahraga: $sportName", fontWeight = FontWeight.Bold)
                Text("Tanggal: ${DateUtils.formatToIndonesianDate(activity.tanggal)}")
                Text("Durasi: ${activity.durasiMenit} menit")
                Text("Intensitas: ${activity.intensitas.replaceFirstChar { it.uppercase() }}")
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Tutup", color = FitGreen)
            }
        }
    )
}
