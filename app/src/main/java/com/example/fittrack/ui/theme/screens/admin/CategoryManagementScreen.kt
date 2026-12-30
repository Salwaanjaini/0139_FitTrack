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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fittrack.data.model.CategoryItem
import com.example.fittrack.viewmodel.AdminMasterViewModel

private val FitGreen = Color(0xFF238B65)
private val FitBackground = Color(0xFFF6F8F6)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryManagementScreen(
    onBack: () -> Unit,
    adminMasterViewModel: AdminMasterViewModel = viewModel()
) {
    val state = adminMasterViewModel.uiState
    var searchQuery by remember { mutableStateOf("") }
    var showForm by remember { mutableStateOf(false) }
    var editingCategory by remember { mutableStateOf<CategoryItem?>(null) }
    var deletingCategory by remember { mutableStateOf<CategoryItem?>(null) }
    var namaKategori by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        adminMasterViewModel.loadCategories()
    }

    val filteredCategories = remember(state.categories, searchQuery) {
        if (searchQuery.isBlank()) state.categories
        else state.categories.filter {
            it.namaKategori.contains(searchQuery, ignoreCase = true) ||
                    it.deskripsi.orEmpty().contains(searchQuery, ignoreCase = true)
        }
    }

    fun openForm(category: CategoryItem?) {
        editingCategory = category
        namaKategori = category?.namaKategori.orEmpty()
        deskripsi = category?.deskripsi.orEmpty()
        showForm = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitBackground)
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
                    tint = FitGreen
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Kelola Kategori Olahraga",
                    color = FitGreen,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Master data kategori dari database",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = FitGreen),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text(
                    state.categories.size.toString(),
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Total kategori dari server",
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
            placeholder = { Text("Cari kategori...") },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = null)
            },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(Modifier.height(12.dp))

        if (state.isLoading) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth(),
                color = FitGreen
            )
        }

        if (state.message.isNotBlank()) {
            Text(
                text = state.message,
                color = if (state.isSuccess) FitGreen else MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        if (!state.isLoading && state.categories.isEmpty()) {
            Text(
                "Belum ada data kategori dari server.",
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
                items = filteredCategories,
                key = { it.idKategori }
            ) { category ->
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
                                category.namaKategori,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                category.deskripsi ?: "-",
                                color = Color.Gray,
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                "ID: ${category.idKategori}",
                                color = Color.Gray,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }

                        IconButton(onClick = { openForm(category) }) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "Edit",
                                tint = FitGreen
                            )
                        }

                        IconButton(onClick = {
                            deletingCategory = category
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
                containerColor = FitGreen
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Tambah Kategori")
        }
    }

    if (showForm) {
        AlertDialog(
            onDismissRequest = { showForm = false },
            title = {
                Text(
                    if (editingCategory == null) "Tambah Kategori"
                    else "Edit Kategori"
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = namaKategori,
                        onValueChange = { namaKategori = it },
                        label = { Text("Nama kategori") },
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
                }
            },
            confirmButton = {
                TextButton(
                    enabled = !state.isLoading && namaKategori.isNotBlank(),
                    onClick = {
                        val current = editingCategory
                        if (current == null) {
                            adminMasterViewModel.createCategory(
                                namaKategori,
                                deskripsi
                            )
                        } else {
                            adminMasterViewModel.updateCategory(
                                current.idKategori,
                                namaKategori,
                                deskripsi
                            )
                        }
                        showForm = false
                    }
                ) {
                    Text("Simpan", color = FitGreen)
                }
            },
            dismissButton = {
                TextButton(onClick = { showForm = false }) {
                    Text("Batal")
                }
            }
        )
    }

    deletingCategory?.let { category ->
        AlertDialog(
            onDismissRequest = { deletingCategory = null },
            title = { Text("Hapus kategori?") },
            text = {
                Text("Kategori '${category.namaKategori}' akan dihapus dari database.")
            },
            confirmButton = {
                TextButton(
                    enabled = !state.isLoading,
                    onClick = {
                        adminMasterViewModel.deleteCategory(
                            category.idKategori
                        )
                        deletingCategory = null
                    }
                ) {
                    Text("Hapus", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { deletingCategory = null }) {
                    Text("Batal")
                }
            }
        )
    }
}