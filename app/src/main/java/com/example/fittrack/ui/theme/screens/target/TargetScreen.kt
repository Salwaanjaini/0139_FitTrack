package com.example.fittrack.ui.screens.target

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fittrack.data.model.TargetItem
import com.example.fittrack.data.model.TargetRequest
import com.example.fittrack.utils.DateUtils
import com.example.fittrack.viewmodel.TargetViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

private val FitGreen = Color(0xFF238B65)
private val FitBackground = Color(0xFFF6F8F6)
private val LightGreen = Color(0xFFE8F5E9)

private val targetDurationOptions = listOf(
    15 to "15 Menit",
    30 to "30 Menit",
    45 to "45 Menit",
    60 to "1 Jam (60 Menit)",
    90 to "1.5 Jam (90 Menit)",
    120 to "2 Jam (120 Menit)",
    150 to "2.5 Jam (150 Menit)",
    180 to "3 Jam (180 Menit)",
    240 to "4 Jam (240 Menit)",
    300 to "5 Jam (300 Menit)"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TargetScreen(
    viewModel: TargetViewModel,
    onBack: () -> Unit
) {
    val state = viewModel.uiState

    var showForm by remember { mutableStateOf(false) }
    var editingTarget by remember {
        mutableStateOf<TargetItem?>(null)
    }
    var deletingTarget by remember {
        mutableStateOf<TargetItem?>(null)
    }
    var detailTarget by remember {
        mutableStateOf<TargetItem?>(null)
    }

    LaunchedEffect(Unit) {
        viewModel.loadData()
    }

    LaunchedEffect(state.message, state.isSuccess) {
        if (state.message.isNotBlank()) {
            // Pesan ditampilkan melalui komponen di bawah.
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Kembali"
                )
            }

            Spacer(Modifier.width(8.dp))

            Column {
                Text(
                    "Target Olahraga",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = FitGreen
                )
                Text(
                    "Atur tujuan kebugaranmu",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = FitGreen
            )
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        "Tetapkan targetmu!",
                        color = Color.White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(5.dp))
                    Text(
                        "Konsisten berolahraga dimulai dari tujuan kecil.",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 12.sp
                    )
                }

                Icon(
                    Icons.Filled.EmojiEvents,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(42.dp)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Daftar Target",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = {
                    editingTarget = null
                    showForm = true
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = FitGreen
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    Icons.Filled.Add,
                    contentDescription = null
                )
                Spacer(Modifier.width(5.dp))
                Text("Tambah")
            }
        }

        if (state.isLoading && state.targets.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = FitGreen)
            }
        } else if (state.targets.isEmpty()) {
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
                        Icons.Filled.Flag,
                        contentDescription = null,
                        tint = FitGreen,
                        modifier = Modifier.size(54.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Belum ada target olahraga.",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Tekan tombol Tambah untuk membuat target.",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    start = 20.dp,
                    end = 20.dp,
                    bottom = 24.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = state.targets,
                    key = { it.idTarget }
                ) { target ->
                    TargetCard(
                        target = target,
                        onClick = {
                            detailTarget = target
                            viewModel.loadDetail(target.idTarget)
                        },
                        onEdit = {
                            editingTarget = target
                            showForm = true
                        },
                        onDelete = {
                            deletingTarget = target
                        }
                    )
                }
            }
        }

        if (state.message.isNotBlank()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = state.message,
                    color = if (state.isSuccess) FitGreen
                    else Color.Red,
                    modifier = Modifier.weight(1f),
                    fontSize = 13.sp
                )

                TextButton(onClick = viewModel::clearMessage) {
                    Text("Tutup")
                }
            }
        }
    }

    if (showForm) {
        TargetFormDialog(
            target = editingTarget,
            isLoading = state.isLoading,
            onDismiss = {
                showForm = false
                editingTarget = null
            },
            onSubmit = { request ->
                if (editingTarget == null) {
                    viewModel.createTarget(request)
                } else {
                    viewModel.updateTarget(
                        editingTarget!!.idTarget,
                        request
                    )
                }

                showForm = false
                editingTarget = null
            }
        )
    }

    deletingTarget?.let { target ->
        AlertDialog(
            onDismissRequest = {
                deletingTarget = null
            },
            title = {
                Text("Hapus Target?")
            },
            text = {
                Text("Target ${target.namaTarget} akan dihapus.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteTarget(target.idTarget)
                        deletingTarget = null
                    }
                ) {
                    Text("Hapus", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        deletingTarget = null
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }

    detailTarget?.let { target ->
        AlertDialog(
            onDismissRequest = {
                detailTarget = null
                viewModel.clearDetail()
            },
            title = {
                Text("Detail Target")
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Nama: ${target.namaTarget}")
                    Text("Durasi: ${target.targetDurasiMenit} menit")
                    Text("Periode: ${target.periode}")
                    Text("Mulai: ${DateUtils.formatToIndonesianDate(target.tanggalMulai)}")
                    Text("Selesai: ${DateUtils.formatToIndonesianDate(target.tanggalSelesai)}")
                    Text("Status: ${target.status}")
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        detailTarget = null
                        viewModel.clearDetail()
                    }
                ) {
                    Text("Tutup")
                }
            }
        )
    }
}

@Composable
private fun TargetCard(
    target: TargetItem,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(LightGreen, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.EmojiEvents,
                        contentDescription = null,
                        tint = FitGreen
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(Modifier.weight(1f)) {
                    Text(
                        target.namaTarget,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        target.periode,
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }

                Surface(
                    color = if (target.status.equals(
                            "aktif",
                            ignoreCase = true
                        )
                    ) LightGreen else Color(0xFFF1F1F1),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        target.status,
                        color = FitGreen,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 5.dp
                        )
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Filled.Timer,
                    contentDescription = null,
                    tint = FitGreen,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(7.dp))
                Text(
                    "${target.targetDurasiMenit} menit",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )
            }

            Spacer(Modifier.height(6.dp))

            Text(
                "${DateUtils.formatToIndonesianDate(target.tanggalMulai)} sampai ${DateUtils.formatToIndonesianDate(target.tanggalSelesai)}",
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = onEdit) {
                    Icon(
                        Icons.Filled.Edit,
                        contentDescription = "Edit",
                        tint = FitGreen
                    )
                }

                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Filled.Delete,
                        contentDescription = "Hapus",
                        tint = Color(0xFFD32F2F)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TargetFormDialog(
    target: TargetItem?,
    isLoading: Boolean,
    onDismiss: () -> Unit,
    onSubmit: (TargetRequest) -> Unit
) {
    var nama by remember(target) {
        mutableStateOf(target?.namaTarget ?: "")
    }
    var durationMinutes by remember(target) {
        mutableStateOf(target?.targetDurasiMenit ?: 60)
    }
    var periode by remember(target) {
        mutableStateOf(target?.periode ?: "Mingguan")
    }
    var tanggalMulai by remember(target) {
        mutableStateOf(target?.tanggalMulai ?: "")
    }
    var tanggalSelesai by remember(target) {
        mutableStateOf(target?.tanggalSelesai ?: "")
    }
    var status by remember(target) {
        mutableStateOf(target?.status ?: "aktif")
    }
    var error by remember {
        mutableStateOf("")
    }

    val periodeOptions = listOf(
        "Harian",
        "Mingguan",
        "Bulanan"
    )

    var durationMenuExpanded by remember { mutableStateOf(false) }
    var periodeExpanded by remember { mutableStateOf(false) }
    var statusExpanded by remember { mutableStateOf(false) }

    var showDatePickerMulai by remember { mutableStateOf(false) }
    var showDatePickerSelesai by remember { mutableStateOf(false) }

    val selectedDurationText = targetDurationOptions.find { it.first == durationMinutes }?.second ?: "$durationMinutes Menit"

    // DatePicker for Tanggal Mulai (Minimal Hari Ini)
    if (showDatePickerMulai) {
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
            onDismissRequest = { showDatePickerMulai = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                            calendar.timeInMillis = millis
                            tanggalMulai = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
                                timeZone = TimeZone.getTimeZone("UTC")
                            }.format(calendar.time)
                        }
                        showDatePickerMulai = false
                    }
                ) {
                    Text("OK", color = FitGreen, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePickerMulai = false }) {
                    Text("Batal")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    // DatePicker for Tanggal Selesai (Minimal Hari Ini)
    if (showDatePickerSelesai) {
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
            onDismissRequest = { showDatePickerSelesai = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                            calendar.timeInMillis = millis
                            tanggalSelesai = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
                                timeZone = TimeZone.getTimeZone("UTC")
                            }.format(calendar.time)
                        }
                        showDatePickerSelesai = false
                    }
                ) {
                    Text("OK", color = FitGreen, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePickerSelesai = false }) {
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
                if (target == null) "Tambah Target"
                else "Edit Target"
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 440.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama target") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                // Duration Selector Dropdown
                Text("Durasi Target (Jam / Menit)", fontSize = 12.sp, color = Color.Gray)

                Column {
                    OutlinedButton(
                        onClick = { durationMenuExpanded = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Timer,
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
                        targetDurationOptions.forEach { (mins, labelText) ->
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

                ExposedDropdownMenuBox(
                    expanded = periodeExpanded,
                    onExpandedChange = {
                        periodeExpanded = !periodeExpanded
                    }
                ) {
                    OutlinedTextField(
                        value = periode,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Periode") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = periodeExpanded
                            )
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = periodeExpanded,
                        onDismissRequest = {
                            periodeExpanded = false
                        }
                    ) {
                        periodeOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    periode = option
                                    periodeExpanded = false
                                }
                            )
                        }
                    }
                }

                // Tanggal Mulai Picker Field
                Column {
                    Text("Tanggal Mulai (Minimal Hari Ini)", fontSize = 12.sp, color = Color.Gray)
                    Spacer(Modifier.height(2.dp))
                    OutlinedTextField(
                        value = if (tanggalMulai.isNotBlank()) DateUtils.formatToIndonesianDate(tanggalMulai) else "",
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDatePickerMulai = true },
                        placeholder = { Text("Pilih tanggal mulai") },
                        trailingIcon = {
                            IconButton(onClick = { showDatePickerMulai = true }) {
                                Icon(
                                    imageVector = Icons.Outlined.CalendarToday,
                                    contentDescription = "Pilih tanggal mulai",
                                    tint = FitGreen
                                )
                            }
                        },
                        singleLine = true
                    )
                }

                // Tanggal Selesai Picker Field
                Column {
                    Text("Tanggal Selesai (Minimal Hari Ini)", fontSize = 12.sp, color = Color.Gray)
                    Spacer(Modifier.height(2.dp))
                    OutlinedTextField(
                        value = if (tanggalSelesai.isNotBlank()) DateUtils.formatToIndonesianDate(tanggalSelesai) else "",
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDatePickerSelesai = true },
                        placeholder = { Text("Pilih tanggal selesai") },
                        trailingIcon = {
                            IconButton(onClick = { showDatePickerSelesai = true }) {
                                Icon(
                                    imageVector = Icons.Outlined.CalendarToday,
                                    contentDescription = "Pilih tanggal selesai",
                                    tint = FitGreen
                                )
                            }
                        },
                        singleLine = true
                    )
                }

                ExposedDropdownMenuBox(
                    expanded = statusExpanded,
                    onExpandedChange = {
                        statusExpanded = !statusExpanded
                    }
                ) {
                    OutlinedTextField(
                        value = status,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Status") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = statusExpanded
                            )
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = statusExpanded,
                        onDismissRequest = {
                            statusExpanded = false
                        }
                    ) {
                        listOf("aktif", "selesai", "dibatalkan")
                            .forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option) },
                                    onClick = {
                                        status = option
                                        statusExpanded = false
                                    }
                                )
                            }
                    }
                }

                if (error.isNotBlank()) {
                    Text(
                        error,
                        color = Color.Red,
                        fontSize = 12.sp
                    )
                }
            }
        },
        confirmButton = {
            Button(
                enabled = !isLoading,
                onClick = {
                    val todayStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Calendar.getInstance().time)

                    when {
                        nama.isBlank() ->
                            error = "Nama target wajib diisi."

                        durationMinutes <= 0 ->
                            error = "Pilih durasi target yang valid."

                        tanggalMulai.isBlank() ->
                            error = "Pilih tanggal mulai target."

                        tanggalSelesai.isBlank() ->
                            error = "Pilih tanggal selesai target."

                        tanggalMulai < todayStr ->
                            error = "Tanggal mulai tidak boleh di hari kemarin (minimal hari ini / besok)."

                        tanggalSelesai < tanggalMulai ->
                            error = "Tanggal selesai tidak boleh sebelum tanggal mulai."

                        else -> {
                            error = ""
                            onSubmit(
                                TargetRequest(
                                    namaTarget = nama.trim(),
                                    targetDurasiMenit = durationMinutes,
                                    periode = periode,
                                    tanggalMulai = tanggalMulai,
                                    tanggalSelesai = tanggalSelesai,
                                    status = status
                                )
                            )
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = FitGreen
                )
            ) {
                Text(if (target == null) "Simpan" else "Perbarui")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        }
    )
}
