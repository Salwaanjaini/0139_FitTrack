
package com.example.fittrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fittrack.data.remote.RetrofitClient
import com.example.fittrack.ui.theme.FitTrackTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FitTrackTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { paddingValues ->

                    HealthScreen(
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}

@Composable
fun HealthScreen(
    modifier: Modifier = Modifier
) {
    var status by remember {
        mutableStateOf("Memeriksa koneksi backend...")
    }

    var server by remember { mutableStateOf("-") }
    var database by remember { mutableStateOf("-") }
    var isLoading by remember { mutableStateOf(false) }
    var isConnected by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    suspend fun checkConnection() {
        isLoading = true
        status = "Menghubungkan ke backend..."
        isConnected = false

        try {
            val response = withContext(Dispatchers.IO) {
                RetrofitClient.apiService.checkHealth()
            }

            server = response.data.server
            database = response.data.database
            status = response.message
            isConnected = response.success

        } catch (e: Exception) {
            status = "Koneksi gagal: ${e.localizedMessage}"
            server = "-"
            database = "-"
        } finally {
            isLoading = false
        }
    }

    LaunchedEffect(Unit) {
        checkConnection()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "FitTrack",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Backend Connection Test",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(28.dp))

        if (isLoading) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(16.dp))
        }

        Text(text = status)

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Server: $server")
        Text(text = "Database: $database")

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = {
                scope.launch {
                    checkConnection()
                }
            },
            enabled = !isLoading
        ) {
            Text("Test Koneksi Ulang")
        }
    }
}
