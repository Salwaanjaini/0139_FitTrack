package com.example.fittrack.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.model.ScheduleItem
import com.example.fittrack.data.model.ScheduleRequest
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.model.defaultMasterSports
import com.example.fittrack.data.repository.ScheduleRepository
import kotlinx.coroutines.launch

data class ScheduleUiState(
    val isLoading: Boolean = false,
    val schedules: List<ScheduleItem> = emptyList(),
    val sports: List<SportItem> = defaultMasterSports,
    val selectedSchedule: ScheduleItem? = null,
    val message: String = "",
    val isSuccess: Boolean = false
)

class ScheduleViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = ScheduleRepository(application)

    var uiState by mutableStateOf(ScheduleUiState())
        private set

    fun loadData() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                refreshLists()
                uiState = uiState.copy(isLoading = false)
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message ?: "Gagal mengambil data jadwal."
                )
            }
        }
    }

    private suspend fun refreshLists() {
        val schedules = try {
            repository.getSchedules()
        } catch (_: Exception) {
            emptyList()
        }

        val sports = try {
            val fetched = repository.getSports()
            if (fetched.isNotEmpty()) fetched else defaultMasterSports
        } catch (_: Exception) {
            defaultMasterSports
        }

        uiState = uiState.copy(
            schedules = schedules,
            sports = sports
        )
    }

    fun createSchedule(request: ScheduleRequest) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                repository.createSchedule(request)
                refreshLists()

                uiState = uiState.copy(
                    isLoading = false,
                    message = "Jadwal berhasil ditambahkan.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message ?: "Gagal menambahkan jadwal.",
                    isSuccess = false
                )
            }
        }
    }

    fun updateSchedule(id: Int, request: ScheduleRequest) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                repository.updateSchedule(id, request)
                refreshLists()

                uiState = uiState.copy(
                    isLoading = false,
                    message = "Jadwal berhasil diperbarui.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message ?: "Gagal memperbarui jadwal.",
                    isSuccess = false
                )
            }
        }
    }

    fun deleteSchedule(id: Int) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                repository.deleteSchedule(id)
                refreshLists()

                uiState = uiState.copy(
                    isLoading = false,
                    message = "Jadwal berhasil dihapus.",
                    isSuccess = true,
                    selectedSchedule = null
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message ?: "Gagal menghapus jadwal.",
                    isSuccess = false
                )
            }
        }
    }

    fun loadDetail(id: Int) {
        viewModelScope.launch {
            try {
                val result = repository.getScheduleDetail(id)

                uiState = uiState.copy(
                    selectedSchedule = result
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    message = e.message ?: "Gagal mengambil detail jadwal."
                )
            }
        }
    }

    fun clearDetail() {
        uiState = uiState.copy(selectedSchedule = null)
    }

    fun clearMessage() {
        uiState = uiState.copy(
            message = "",
            isSuccess = false
        )
    }
}
