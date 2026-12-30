package com.example.fittrack.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.viewmodel.AdminMasterViewModel

private val SportFitGreen = Color(0xFF238B65)
private val SportBackground = Color(0xFFF6F8F6)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SportsManagementScreen(
    onBack: () -> Unit,
    adminMasterViewModel: AdminMasterViewModel = viewModel()
) {
    val state = adminMasterViewModel.uiState

    var searchQuery by remember { mutableStateOf("") }
    var showForm by remember { mutableStateOf(false) }
    var editingSport by remember { mutableStateOf<SportItem?>(null) }
    var deletingSport by remember { mutableStateOf<SportItem?>(null) }

    var idKategoriInput by remember { mutableStateOf("") }
    var namaOlahraga by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("aktif") }

    LaunchedEffect(Unit) {
        adminMasterViewModel.loadAll()
    }

    val filteredSports = remember(state.sports, searchQuery) {
        if (searchQuery.isBlank()) state.sports
        else state.sports.filter {
            it.namaOlahraga.contains(searchQuery, ignoreCase = true) ||
                    it.deskripsi.orEmpty().contains(searchQuery, ignoreCase = true)
        }
    }

    fun openForm(sport: SportItem?) {
        editingSport = sport
        idKategoriInput = sport?.idKategori?.toString().orEmpty()
        namaOlahraga = sport?.namaOlahraga.orEmpty()
        deskripsi = sport?.deskripsi.orEmpty()
        status = sport?.status ?: "aktif"
        showForm = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SportBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = SportFitGreen
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Kelola Data Olahraga",
                    color = SportFitGreen,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Master data olahraga dari database",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = SportFitGreen
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text(
                    state.sports.size.toString(),
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Total data olahraga dari server",
                    color = Color.White
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text("Cari jenis olahraga...") },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = null)
            },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(Modifier.height(12.dp))

        if (state.isLoading) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth(),
                color = SportFitGreen
            )
        }

        if (state.message.isNotBlank()) {
            Text(
                text = state.message,
                color = if (state.isSuccess) {
                    SportFitGreen
                } else {
                    MaterialTheme.colorScheme.error
                },
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        if (!state.isLoading && state.sports.isEmpty()) {
            Text(
                "Belum ada data olahraga dari server.",
                color = Color.Gray,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(
                items = filteredSports,
                key = { it.idOlahraga }
            ) { sport ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                sport.namaOlahraga,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                sport.deskripsi ?: "-",
                                color = Color.Gray,
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                "Kategori ID: ${sport.idKategori}",
                                color = Color.Gray,
                                style = MaterialTheme.typography.labelSmall
                            )
                            Text(
                                "Status: ${sport.status ?: "-"}",
                                color = SportFitGreen,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }

                        IconButton(onClick = { openForm(sport) }) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "Edit",
                                tint = SportFitGreen
                            )
                        }

                        IconButton(onClick = {
                            deletingSport = sport
                        }) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Hapus",
                                tint = Color.Red
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = { openForm(null) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = SportFitGreen
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Tambah Data Olahraga")
        }
    }

    if (showForm) {
        AlertDialog(
            onDismissRequest = { showForm = false },
            title = {
                Text(
                    if (editingSport == null) {
                        "Tambah Data Olahraga"
                    } else {
                        "Edit Data Olahraga"
                    }
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = idKategoriInput,
                        onValueChange = {
                            idKategoriInput = it.filter(Char::isDigit)
                        },
                        label = { Text("ID Kategori") },
                        supportingText = {
                            Text("Masukkan ID kategori yang tersedia di database.")
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = namaOlahraga,
                        onValueChange = { namaOlahraga = it },
                        label = { Text("Nama olahraga") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = deskripsi,
                        onValueChange = { deskripsi = it },
                        label = { Text("Deskripsi") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )

                    Text("Status olahraga")

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = status == "aktif",
                            onClick = { status = "aktif" }
                        )
                        Text("Aktif")

                        Spacer(Modifier.width(16.dp))

                        RadioButton(
                            selected = status == "nonaktif",
                            onClick = { status = "nonaktif" }
                        )
                        Text("Nonaktif")
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = !state.isLoading &&
                            idKategoriInput.toIntOrNull() != null &&
                            (idKategoriInput.toIntOrNull() ?: 0) > 0 &&
                            namaOlahraga.isNotBlank(),
                    onClick = {
                        val categoryId = idKategoriInput.toInt()

                        val current = editingSport

                        if (current == null) {
                            adminMasterViewModel.createSport(
                                idKategori = categoryId,
                                namaOlahraga = namaOlahraga,
                                deskripsi = deskripsi,
                                status = status
                            )
                        } else {
                            adminMasterViewModel.updateSport(
                                id = current.idOlahraga,
                                idKategori = categoryId,
                                namaOlahraga = namaOlahraga,
                                deskripsi = deskripsi,
                                status = status
                            )
                        }

                        showForm = false
                    }
                ) {
                    Text("Simpan", color = SportFitGreen)
                }
            },
            dismissButton = {
                TextButton(onClick = { showForm = false }) {
                    Text("Batal")
                }
            }
        )
    }

    deletingSport?.let { sport ->
        AlertDialog(
            onDismissRequest = { deletingSport = null },
            title = { Text("Hapus data olahraga?") },
            text = {
                Text(
                    "Data '${sport.namaOlahraga}' akan dihapus dari database."
                )
            },
            confirmButton = {
                TextButton(
                    enabled = !state.isLoading,
                    onClick = {
                        adminMasterViewModel.deleteSport(
                            sport.idOlahraga
                        )
                        deletingSport = null
                    }
                ) {
                    Text("Hapus", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { deletingSport = null }) {
                    Text("Batal")
                }
            }
        )
    }
}