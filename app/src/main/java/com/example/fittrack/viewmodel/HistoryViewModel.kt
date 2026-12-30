package com.example.fittrack.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.model.HistoryItem
import com.example.fittrack.data.repository.HistoryRepository
import kotlinx.coroutines.launch

data class HistoryUiState(
    val isLoading: Boolean = false,
    val history: List<HistoryItem> = emptyList(),
    val message: String = ""
)

class HistoryViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = HistoryRepository(application)

    var uiState by mutableStateOf(HistoryUiState())
        private set

    fun loadHistory() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = ""
            )

            try {
                val result = repository.getHistory()

                uiState = uiState.copy(
                    isLoading = false,
                    history = result,
                    message = ""
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    history = emptyList(),
                    message = e.message
                        ?: "Gagal mengambil riwayat aktivitas."
                )
            }
        }
    }
}