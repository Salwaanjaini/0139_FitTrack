package com.example.fittrack.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.model.User
import com.example.fittrack.data.repository.ProfileRepository
import kotlinx.coroutines.launch

data class ProfileUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val usersList: List<User> = emptyList(),
    val message: String? = null,
    val isSuccess: Boolean = false
)

class ProfileViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = ProfileRepository(application)

    var uiState = mutableStateOf(ProfileUiState())
        private set

    private fun updateState(state: ProfileUiState) {
        uiState.value = state
    }

    fun setUser(user: User?) {
        if (user != null) {
            updateState(uiState.value.copy(user = user))
        }
    }

    fun loadProfile() {
        viewModelScope.launch {
            updateState(
                uiState.value.copy(
                    isLoading = true,
                    message = null
                )
            )

            try {
                val freshUser = repository.getProfile()

                updateState(
                    uiState.value.copy(
                        isLoading = false,
                        user = freshUser,
                        message = null
                    )
                )
            } catch (e: Exception) {
                updateState(
                    uiState.value.copy(
                        isLoading = false,
                        message = e.message ?: "Gagal memuat data profil."
                    )
                )
            }
        }
    }

    fun loadUsersList() {
        viewModelScope.launch {
            updateState(
                uiState.value.copy(
                    isLoading = true,
                    message = null
                )
            )

            try {
                val fetchedUsers = repository.getUsers()

                updateState(
                    uiState.value.copy(
                        isLoading = false,
                        usersList = fetchedUsers,
                        message = null
                    )
                )
            } catch (e: Exception) {
                updateState(
                    uiState.value.copy(
                        isLoading = false,
                        usersList = emptyList(),
                        message = e.message
                            ?: "Gagal mengambil daftar pengguna dari server."
                    )
                )
            }
        }
    }

    fun updateProfile(
        nama: String,
        email: String,
        onSuccess: ((User) -> Unit)? = null
    ) {
        if (nama.isBlank() || email.isBlank()) {
            updateState(
                uiState.value.copy(
                    message = "Nama dan email tidak boleh kosong.",
                    isSuccess = false
                )
            )
            return
        }

        viewModelScope.launch {
            updateState(
                uiState.value.copy(
                    isLoading = true,
                    message = null,
                    isSuccess = false
                )
            )

            try {
                val updatedUser = repository.updateProfile(
                    nama.trim(),
                    email.trim()
                )

                updateState(
                    uiState.value.copy(
                        isLoading = false,
                        user = updatedUser,
                        message = "Profil berhasil diperbarui.",
                        isSuccess = true
                    )
                )

                onSuccess?.invoke(updatedUser)
            } catch (e: Exception) {
                updateState(
                    uiState.value.copy(
                        isLoading = false,
                        message = e.message
                            ?: "Gagal memperbarui profil.",
                        isSuccess = false
                    )
                )
            }
        }
    }

    fun clearMessage() {
        updateState(
            uiState.value.copy(
                message = null,
                isSuccess = false
            )
        )
    }
}