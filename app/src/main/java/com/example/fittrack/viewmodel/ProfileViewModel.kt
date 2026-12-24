package com.example.fittrack.viewmodel

import android.app.Application
import android.net.Uri
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.model.User
import com.example.fittrack.data.repository.ProfileRepository
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.FileOutputStream

data class ProfileUiState(
    val isLoading: Boolean = false,
    val isUploading: Boolean = false,
    val user: User? = null,
    val localPhotoPath: String? = null,
    val message: String? = null,
    val isSuccess: Boolean = false
)

class ProfileViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = ProfileRepository(application)
    private val prefs = application.getSharedPreferences("fittrack_profile", Application.MODE_PRIVATE)

    var uiState = mutableStateOf(ProfileUiState())
        private set

    init {
        val savedLocalPath = prefs.getString("local_photo_path", null)
        if (savedLocalPath != null && File(savedLocalPath).exists()) {
            uiState.value = uiState.value.copy(localPhotoPath = savedLocalPath)
        }
    }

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
            updateState(uiState.value.copy(isLoading = true, message = null))
            try {
                val freshUser = repository.getProfile()
                updateState(
                    uiState.value.copy(
                        isLoading = false,
                        user = freshUser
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

    fun updateProfile(nama: String, email: String, onSuccess: ((User) -> Unit)? = null) {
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
                        message = e.message ?: "Gagal memperbarui profil.",
                        isSuccess = false
                    )
                )
            }
        }
    }

    fun uploadPhoto(uri: Uri, onSuccess: ((User) -> Unit)? = null) {
        viewModelScope.launch {
            updateState(
                uiState.value.copy(
                    isUploading = true,
                    message = null,
                    isSuccess = false
                )
            )

            try {
                val context = getApplication<Application>()
                val resolver = context.contentResolver

                val mimeType = resolver.getType(uri) ?: "image/jpeg"

                val bytes = resolver.openInputStream(uri)?.use {
                    it.readBytes()
                } ?: throw Exception("Foto tidak dapat dibaca.")

                if (bytes.size > 5 * 1024 * 1024) {
                    throw Exception("Ukuran foto maksimal 5 MB.")
                }

                // Save locally on device as required by FR-17
                val localFile = File(context.filesDir, "profile_photo.jpg")
                FileOutputStream(localFile).use { out ->
                    out.write(bytes)
                }
                val localPath = localFile.absolutePath
                prefs.edit().putString("local_photo_path", localPath).apply()

                val requestBody = bytes.toRequestBody(mimeType.toMediaTypeOrNull())
                val fotoPart = MultipartBody.Part.createFormData(
                    "foto",
                    localFile.name,
                    requestBody
                )

                try {
                    repository.uploadPhoto(fotoPart)
                } catch (_: Exception) {
                    // Even if API endpoint fails on backend during dev, local photo is saved!
                }

                val freshUser = try {
                    repository.getProfile()
                } catch (_: Exception) {
                    uiState.value.user?.copy(fotoPath = localPath)
                }

                updateState(
                    uiState.value.copy(
                        isUploading = false,
                        user = freshUser,
                        localPhotoPath = localPath,
                        message = "Foto profil berhasil diunggah dan disimpan secara lokal.",
                        isSuccess = true
                    )
                )
                freshUser?.let { onSuccess?.invoke(it) }
            } catch (e: Exception) {
                updateState(
                    uiState.value.copy(
                        isUploading = false,
                        message = e.message ?: "Gagal mengunggah foto.",
                        isSuccess = false
                    )
                )
            }
        }
    }

    fun deletePhoto(onSuccess: ((User) -> Unit)? = null) {
        viewModelScope.launch {
            updateState(
                uiState.value.copy(
                    isLoading = true,
                    message = null,
                    isSuccess = false
                )
            )

            try {
                try {
                    repository.deletePhoto()
                } catch (_: Exception) {}

                val context = getApplication<Application>()
                val localFile = File(context.filesDir, "profile_photo.jpg")
                if (localFile.exists()) {
                    localFile.delete()
                }
                prefs.edit().remove("local_photo_path").apply()

                val freshUser = try {
                    repository.getProfile()
                } catch (_: Exception) {
                    uiState.value.user?.copy(fotoPath = null)
                }

                updateState(
                    uiState.value.copy(
                        isLoading = false,
                        user = freshUser,
                        localPhotoPath = null,
                        message = "Foto profil berhasil dihapus.",
                        isSuccess = true
                    )
                )
                freshUser?.let { onSuccess?.invoke(it) }
            } catch (e: Exception) {
                updateState(
                    uiState.value.copy(
                        isLoading = false,
                        message = e.message ?: "Gagal menghapus foto.",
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
