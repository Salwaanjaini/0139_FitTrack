package com.example.fittrack.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.model.ActivityItem
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.repository.StatisticsRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class SportStatistic(
    val namaOlahraga: String,
    val jumlahAktivitas: Int,
    val totalDurasi: Int
)

data class IntensityStatistic(
    val intensitas: String,
    val jumlahAktivitas: Int
)

data class StatisticsUiState(
    val isLoading: Boolean = false,
    val activities: List<ActivityItem> = emptyList(),
    val sports: List<SportItem> = emptyList(),
    val sportStatistics: List<SportStatistic> = emptyList(),
    val intensityStatistics: List<IntensityStatistic> = emptyList(),
    val totalActivities: Int = 0,
    val totalDuration: Int = 0,
    val averageDuration: Int = 0,
    val message: String? = null
)

class StatisticsViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = StatisticsRepository(application)

    var uiState by mutableStateOf(StatisticsUiState())
        private set

    fun loadStatistics() {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                message = null
            )

            try {
                val activities = repository.getActivities()
                val sports = repository.getSports()

                val sportStatistics = activities
                    .groupBy { it.idOlahraga }
                    .map { (sportId, activityList) ->

                        val sportName = sports.find {
                            it.idOlahraga == sportId
                        }?.namaOlahraga ?: "Olahraga lainnya"

                        SportStatistic(
                            namaOlahraga = sportName,
                            jumlahAktivitas = activityList.size,
                            totalDurasi = activityList.sumOf {
                                it.durasiMenit
                            }
                        )
                    }
                    .sortedByDescending { it.jumlahAktivitas }

                val intensityStatistics = activities
                    .groupBy {
                        it.intensitas.ifBlank { "Tidak diketahui" }
                    }
                    .map { (intensity, activityList) ->
                        IntensityStatistic(
                            intensitas = intensity,
                            jumlahAktivitas = activityList.size
                        )
                    }
                    .sortedByDescending { it.jumlahAktivitas }

                val totalDuration = activities.sumOf {
                    it.durasiMenit
                }

                uiState = StatisticsUiState(
                    isLoading = false,
                    activities = activities,
                    sports = sports,
                    sportStatistics = sportStatistics,
                    intensityStatistics = intensityStatistics,
                    totalActivities = activities.size,
                    totalDuration = totalDuration,
                    averageDuration = if (activities.isNotEmpty()) {
                        totalDuration / activities.size
                    } else {
                        0
                    }
                )

            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    message = e.message ?: "Gagal memuat statistik."
                )
            }
        }
    }
}