package com.ezhovkirill.labgit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ezhovkirill.labgit.ui.theme.LabgitTheme
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LabgitTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
                    AppContent(
                        modifier = Modifier
                            .padding(paddingValues)
                            .fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
fun AppContent(modifier: Modifier = Modifier) {
    val currentClockState by produceState(initialValue = TimeFormatter.now()) {
        while (true) {
            delay(1000)
            value = TimeFormatter.now()
        }
    }

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GreetingHeader()
            Spacer(modifier = Modifier.height(20.dp))
            ClockDisplay(time = currentClockState)
        }
    }
}

@Composable
private fun GreetingHeader() {
    Text(
        text = "Привет",
        style = MaterialTheme.typography.displayMedium,
        fontWeight = FontWeight.Bold
    )
}

@Composable
private fun ClockDisplay(time: String) {
    Text(
        text = time,
        style = MaterialTheme.typography.headlineSmall
    )
}

object TimeFormatter {
    private const val PATTERN = "HH:mm:ss"
    
    fun now(): String {
        return SimpleDateFormat(PATTERN, Locale.getDefault()).format(Date())
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    LabgitTheme {
        AppContent()
    }
}
