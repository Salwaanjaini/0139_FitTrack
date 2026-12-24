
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

enum class SessionStatus {
    VALID,
    INVALID,
    NETWORK_ERROR
}

class AuthViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = AuthRepository(application)

    var uiState by mutableStateOf(AuthUiState())
        private set

    var sessionStatus by mutableStateOf<SessionStatus?>(null)
        private set

    fun register(
        nama: String,
        email: String,
        password: String
    ) {
        if (nama.isBlank() || email.isBlank() || password.isBlank()) {
            updateMessage("Semua kolom wajib diisi.")
            return
        }

        if (password.length < 8) {
            updateMessage("Password minimal 8 karakter.")
            return
        }

        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)

            try {
                val result = repository.register(nama, email, password)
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

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            updateMessage("Email dan password wajib diisi.")
            return
        }

        viewModelScope.launch {
            uiState = AuthUiState(isLoading = true)

            try {
                val result = repository.login(email, password)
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

    fun validateSession(onResult: (SessionStatus, User?) -> Unit) {
        viewModelScope.launch {
            if (!repository.isLoggedIn()) {
                sessionStatus = SessionStatus.INVALID
                onResult(SessionStatus.INVALID, null)
                return@launch
            }

            try {
                val user = repository.getProfile()
                uiState = AuthUiState(
                    isSuccess = true,
                    user = user
                )
                sessionStatus = SessionStatus.VALID
                onResult(SessionStatus.VALID, user)

            } catch (e: HttpException) {
                if (e.code() == 401 || e.code() == 403) {
                    repository.clearSession()
                    sessionStatus = SessionStatus.INVALID
                    onResult(SessionStatus.INVALID, null)
                } else {
                    sessionStatus = SessionStatus.NETWORK_ERROR
                    onResult(SessionStatus.NETWORK_ERROR, null)
                }
            } catch (e: Exception) {
                sessionStatus = SessionStatus.NETWORK_ERROR
                onResult(SessionStatus.NETWORK_ERROR, null)
            }
        }
    }

    fun logout() {
        repository.clearSession()
        uiState = AuthUiState(message = "Kamu berhasil keluar dari sesi.")
        sessionStatus = SessionStatus.INVALID
    }

    fun updateCurrentUser(user: User) {
        uiState = uiState.copy(user = user)
    }

    fun refreshProfile() {
        viewModelScope.launch {
            try {
                val user = repository.getProfile()
                uiState = uiState.copy(user = user)
            } catch (_: Exception) {}
        }
    }

    fun resetState() {
        uiState = AuthUiState()
    }

    private fun updateMessage(message: String) {
        uiState = AuthUiState(message = message)
    }
}
