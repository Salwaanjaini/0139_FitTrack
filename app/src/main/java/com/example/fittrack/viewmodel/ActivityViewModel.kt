package com.example.fittrack.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.model.ActivityItem
import com.example.fittrack.data.model.ActivityRequest
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.repository.ActivityRepository
import kotlinx.coroutines.launch

val defaultMasterSports = listOf(
    SportItem(1, 1, "Bersepeda", "Aktivitas gowes sepeda luar/dalam ruangan.", "aktif"),
    SportItem(2, 1, "Lari (Running)", "Latihan lari aerobik lintasan atau outdoor.", "aktif"),
    SportItem(3, 1, "Renang", "Aktivitas gaya renang bebas atau dada.", "aktif"),
    SportItem(4, 3, "Yoga", "Latihan peregangan, ketenangan, dan keseimbangan.", "aktif"),
    SportItem(5, 2, "Gym / Weight Training", "Latihan angkat beban di area fitness.", "aktif"),
    SportItem(6, 4, "Basket", "Olahraga permainan bola basket.", "aktif"),
    SportItem(7, 4, "Futsal", "Olahraga permainan bola lapangan dalam ruangan.", "aktif"),
    SportItem(8, 4, "Jalan Santai", "Aktivitas jalan kaki ringan harian.", "aktif")
)

data class ActivityUiState(
    val isLoading: Boolean = false,
    val activities: List<ActivityItem> = emptyList(),
    val sports: List<SportItem> = defaultMasterSports,
    val selectedActivity: ActivityItem? = null,
    val message: String = "",
    val isSuccess: Boolean = false
)

class ActivityViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = ActivityRepository(application)

    var uiState by mutableStateOf(ActivityUiState())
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

                uiState = uiState.copy(
                    isLoading = false
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message ?: "Gagal mengambil data."
                )
            }
        }
    }

    private suspend fun refreshLists() {
        val activities = try {
            repository.getActivities()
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
            activities = activities,
            sports = sports
        )
    }

    fun createActivity(request: ActivityRequest) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                repository.createActivity(request)
                refreshLists()

                uiState = uiState.copy(
                    isLoading = false,
                    message = "Aktivitas berhasil ditambahkan.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message ?: "Gagal menambahkan aktivitas.",
                    isSuccess = false
                )
            }
        }
    }

    fun updateActivity(id: Int, request: ActivityRequest) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                repository.updateActivity(id, request)
                refreshLists()

                uiState = uiState.copy(
                    isLoading = false,
                    message = "Aktivitas berhasil diperbarui.",
                    isSuccess = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message ?: "Gagal memperbarui aktivitas.",
                    isSuccess = false
                )
            }
        }
    }

    fun deleteActivity(id: Int) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = "",
                isSuccess = false
            )

            try {
                repository.deleteActivity(id)
                refreshLists()

                uiState = uiState.copy(
                    isLoading = false,
                    message = "Aktivitas berhasil dihapus.",
                    isSuccess = true,
                    selectedActivity = null
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message ?: "Gagal menghapus aktivitas.",
                    isSuccess = false
                )
            }
        }
    }

    fun loadDetail(id: Int) {
        viewModelScope.launch {
            try {
                val activity = repository.getActivityDetail(id)

                uiState = uiState.copy(
                    selectedActivity = activity
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    message = e.message ?: "Gagal mengambil detail.",
                    isSuccess = false
                )
            }
        }
    }

    fun clearDetail() {
        uiState = uiState.copy(
            selectedActivity = null
        )
    }

    fun clearMessage() {
        uiState = uiState.copy(
            message = "",
            isSuccess = false
        )
    }
}
