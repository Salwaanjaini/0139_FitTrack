package com.example.fittrack.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.model.TargetItem
import com.example.fittrack.data.model.TargetRequest
import com.example.fittrack.data.repository.TargetRepository
import kotlinx.coroutines.launch

data class TargetUiState(
    val isLoading: Boolean = false,
    val targets: List<TargetItem> = emptyList(),
    val selectedTarget: TargetItem? = null,
    val message: String = "",
    val isSuccess: Boolean = false
)

class TargetViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = TargetRepository(application)

    var uiState by mutableStateOf(TargetUiState())
        private set

    fun loadData() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                val targets = repository.getTargets()

                uiState = uiState.copy(
                    isLoading = false,
                    targets = targets
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message
                        ?: "Gagal mengambil data target."
                )
            }
        }
    }

    fun createTarget(request: TargetRequest) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                repository.createTarget(request)

                val targets = repository.getTargets()

                uiState = uiState.copy(
                    isLoading = false,
                    targets = targets,
                    message = "Target berhasil ditambahkan.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message
                        ?: "Gagal menambahkan target.",
                    isSuccess = false
                )
            }
        }
    }

    fun updateTarget(
        id: Int,
        request: TargetRequest
    ) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                repository.updateTarget(id, request)

                val targets = repository.getTargets()

                uiState = uiState.copy(
                    isLoading = false,
                    targets = targets,
                    message = "Target berhasil diperbarui.",
                    isSuccess = true,
                    selectedTarget = null
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message
                        ?: "Gagal memperbarui target.",
                    isSuccess = false
                )
            }
        }
    }

    fun deleteTarget(id: Int) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                repository.deleteTarget(id)

                val targets = repository.getTargets()

                uiState = uiState.copy(
                    isLoading = false,
                    targets = targets,
                    selectedTarget = null,
                    message = "Target berhasil dihapus.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message
                        ?: "Gagal menghapus target.",
                    isSuccess = false
                )
            }
        }
    }

    fun loadDetail(id: Int) {
        viewModelScope.launch {
            try {
                val result = repository.getTargetDetail(id)

                uiState = uiState.copy(
                    selectedTarget = result
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    message = e.message
                        ?: "Gagal mengambil detail target."
                )
            }
        }
    }

    fun clearDetail() {
        uiState = uiState.copy(
            selectedTarget = null
        )
    }

    fun clearMessage() {
        uiState = uiState.copy(
            message = "",
            isSuccess = false
        )
    }
}