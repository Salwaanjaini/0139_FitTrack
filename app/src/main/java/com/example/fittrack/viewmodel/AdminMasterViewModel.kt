package com.example.fittrack.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.model.CategoryItem
import com.example.fittrack.data.model.CategoryRequest
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.model.SportRequest
import com.example.fittrack.data.repository.AdminMasterRepository
import kotlinx.coroutines.launch

data class AdminMasterUiState(
    val isLoading: Boolean = false,
    val categories: List<CategoryItem> = emptyList(),
    val sports: List<SportItem> = emptyList(),
    val message: String = "",
    val isSuccess: Boolean = false
)

class AdminMasterViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = AdminMasterRepository(application)

    var uiState by mutableStateOf(AdminMasterUiState())
        private set

    // =========================
    // LOAD DATA
    // =========================

    fun loadCategories() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = ""
            )

            try {
                val result = repository.getCategories()

                uiState = uiState.copy(
                    isLoading = false,
                    categories = result,
                    message = ""
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    categories = emptyList(),
                    message = e.message
                        ?: "Gagal mengambil data kategori.",
                    isSuccess = false
                )
            }
        }
    }

    fun loadSports() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = ""
            )

            try {
                val result = repository.getSports()

                uiState = uiState.copy(
                    isLoading = false,
                    sports = result,
                    message = ""
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    sports = emptyList(),
                    message = e.message
                        ?: "Gagal mengambil data olahraga.",
                    isSuccess = false
                )
            }
        }
    }

    fun loadAll() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = ""
            )

            try {
                val categories = repository.getCategories()
                val sports = repository.getSports()

                uiState = uiState.copy(
                    isLoading = false,
                    categories = categories,
                    sports = sports,
                    message = ""
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message
                        ?: "Gagal mengambil master data.",
                    isSuccess = false
                )
            }
        }
    }

    // =========================
    // CREATE CATEGORY
    // =========================

    fun createCategory(
        namaKategori: String,
        deskripsi: String?
    ) {
        if (namaKategori.isBlank()) {
            showMessage("Nama kategori wajib diisi.")
            return
        }

        viewModelScope.launch {
            startLoading()

            try {
                repository.createCategory(
                    CategoryRequest(
                        namaKategori = namaKategori.trim(),
                        deskripsi = deskripsi?.trim()?.ifBlank { null }
                    )
                )

                val updated = repository.getCategories()

                uiState = uiState.copy(
                    isLoading = false,
                    categories = updated,
                    message = "Kategori berhasil ditambahkan.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                fail(e, "Gagal menambahkan kategori.")
            }
        }
    }

    // =========================
    // UPDATE CATEGORY
    // =========================

    fun updateCategory(
        id: Int,
        namaKategori: String,
        deskripsi: String?
    ) {
        if (namaKategori.isBlank()) {
            showMessage("Nama kategori wajib diisi.")
            return
        }

        viewModelScope.launch {
            startLoading()

            try {
                repository.updateCategory(
                    id,
                    CategoryRequest(
                        namaKategori = namaKategori.trim(),
                        deskripsi = deskripsi?.trim()?.ifBlank { null }
                    )
                )

                val updated = repository.getCategories()

                uiState = uiState.copy(
                    isLoading = false,
                    categories = updated,
                    message = "Kategori berhasil diperbarui.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                fail(e, "Gagal memperbarui kategori.")
            }
        }
    }

    // =========================
    // DELETE CATEGORY
    // =========================

    fun deleteCategory(id: Int) {
        viewModelScope.launch {
            startLoading()

            try {
                repository.deleteCategory(id)

                val updated = repository.getCategories()

                uiState = uiState.copy(
                    isLoading = false,
                    categories = updated,
                    message = "Kategori berhasil dihapus.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                fail(e, "Gagal menghapus kategori.")
            }
        }
    }

    // =========================
    // CREATE SPORT
    // =========================

    fun createSport(
        idKategori: Int,
        namaOlahraga: String,
        deskripsi: String?,
        status: String = "aktif"
    ) {
        if (idKategori <= 0 || namaOlahraga.isBlank()) {
            showMessage("Kategori dan nama olahraga wajib diisi.")
            return
        }

        viewModelScope.launch {
            startLoading()

            try {
                repository.createSport(
                    SportRequest(
                        idKategori = idKategori,
                        namaOlahraga = namaOlahraga.trim(),
                        deskripsi = deskripsi?.trim()?.ifBlank { null },
                        status = status
                    )
                )

                val updated = repository.getSports()

                uiState = uiState.copy(
                    isLoading = false,
                    sports = updated,
                    message = "Olahraga berhasil ditambahkan.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                fail(e, "Gagal menambahkan olahraga.")
            }
        }
    }

    // =========================
    // UPDATE SPORT
    // =========================

    fun updateSport(
        id: Int,
        idKategori: Int,
        namaOlahraga: String,
        deskripsi: String?,
        status: String
    ) {
        if (idKategori <= 0 || namaOlahraga.isBlank()) {
            showMessage("Kategori dan nama olahraga wajib diisi.")
            return
        }

        viewModelScope.launch {
            startLoading()

            try {
                repository.updateSport(
                    id,
                    SportRequest(
                        idKategori = idKategori,
                        namaOlahraga = namaOlahraga.trim(),
                        deskripsi = deskripsi?.trim()?.ifBlank { null },
                        status = status
                    )
                )

                val updated = repository.getSports()

                uiState = uiState.copy(
                    isLoading = false,
                    sports = updated,
                    message = "Olahraga berhasil diperbarui.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                fail(e, "Gagal memperbarui olahraga.")
            }
        }
    }

    // =========================
    // DELETE SPORT
    // =========================

    fun deleteSport(id: Int) {
        viewModelScope.launch {
            startLoading()

            try {
                repository.deleteSport(id)

                val updated = repository.getSports()

                uiState = uiState.copy(
                    isLoading = false,
                    sports = updated,
                    message = "Olahraga berhasil dihapus.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                fail(e, "Gagal menghapus olahraga.")
            }
        }
    }

    // =========================
    // HELPER
    // =========================

    private fun startLoading() {
        uiState = uiState.copy(
            isLoading = true,
            message = "",
            isSuccess = false
        )
    }

    private fun showMessage(message: String) {
        uiState = uiState.copy(
            message = message,
            isSuccess = false
        )
    }

    private fun fail(
        exception: Exception,
        fallback: String
    ) {
        uiState = uiState.copy(
            isLoading = false,
            message = exception.message ?: fallback,
            isSuccess = false
        )
    }

    fun clearMessage() {
        uiState = uiState.copy(
            message = "",
            isSuccess = false
        )
    }
}