
package com.example.fittrack.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.model.User
import com.example.fittrack.data.repository.AuthRepository
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class AuthUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val message: String = "",
    val user: User? = null
)

class AuthViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = AuthRepository(application)

    var uiState by mutableStateOf(AuthUiState())
        private set

    fun register(
        nama: String,
        email: String,
        password: String
    ) {
        if (
            nama.isBlank() ||
            email.isBlank() ||
            password.isBlank()
        ) {
            updateMessage("Semua kolom wajib diisi.")
            return
        }

        if (
            !android.util.Patterns.EMAIL_ADDRESS
                .matcher(email.trim()).matches()
        ) {
            updateMessage("Format email tidak valid.")
            return
        }

        if (password.length < 8) {
            updateMessage("Password minimal 8 karakter.")
            return
        }

        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)

            try {
                val result = repository.register(
                    nama = nama,
                    email = email,
                    password = password
                )

                uiState = AuthUiState(
                    isSuccess = true,
                    message = "Registrasi berhasil.",
                    user = result.user
                )

            } catch (e: Exception) {
                uiState = AuthUiState(
                    message = e.message ?: "Registrasi gagal."
                )
            }
        }
    }

    fun login(
        email: String,
        password: String
    ) {
        if (email.isBlank() || password.isBlank()) {
            updateMessage("Email dan password wajib diisi.")
            return
        }

        if (
            !android.util.Patterns.EMAIL_ADDRESS
                .matcher(email.trim()).matches()
        ) {
            updateMessage("Format email tidak valid.")
            return
        }

        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)

            try {
                val result = repository.login(
                    email = email,
                    password = password
                )

                uiState = AuthUiState(
                    isSuccess = true,
                    message = "Login berhasil.",
                    user = result.user
                )

            } catch (e: Exception) {
                uiState = AuthUiState(
                    message = e.message ?: "Login gagal."
                )
            }
        }
    }

    fun validateSession(
        onResult: (User?) -> Unit
    ) {
        viewModelScope.launch {
            if (!repository.isLoggedIn()) {
                uiState = AuthUiState()
                onResult(null)
                return@launch
            }

            uiState = AuthUiState(isLoading = true)

            try {
                val user = repository.getProfile()

                uiState = AuthUiState(
                    isSuccess = true,
                    message = "Sesi berhasil divalidasi.",
                    user = user
                )

                onResult(user)

            } catch (e: HttpException) {
                if (e.code() == 401 || e.code() == 403) {
                    repository.clearSession()
                }

                uiState = AuthUiState(
                    message = "Sesi tidak dapat divalidasi."
                )

                onResult(null)

            } catch (e: Exception) {
                uiState = AuthUiState(
                    message = "Tidak dapat menghubungi server."
                )

                onResult(null)
            }
        }
    }

    fun loadProfile() {
        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)

            try {
                val user = repository.getProfile()

                uiState = AuthUiState(
                    isSuccess = true,
                    message = "Profil berhasil dimuat.",
                    user = user
                )

            } catch (e: Exception) {
                uiState = AuthUiState(
                    message = e.message ?: "Gagal mengambil profil."
                )
            }
        }
    }

    fun logout() {
        repository.clearSession()

        uiState = AuthUiState(
            message = "Kamu berhasil keluar dari sesi."
        )
    }

    fun resetState() {
        uiState = AuthUiState()
    }

    private fun updateMessage(message: String) {
        uiState = AuthUiState(message = message)
    }
}
