package com.safeguard.parentalcontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DashboardScreen()
                }
            }
        }
    }
}

@Composable
fun DashboardScreen() {
    var consentGiven by remember { mutableStateOf(true) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "SafeGuard Parental Control", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Consent Status", style = MaterialTheme.typography.titleMedium)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = if (consentGiven) "Location & Monitoring Active (Consent Granted)" else "Monitoring Paused")
                    Switch(checked = consentGiven, onCheckedChange = { consentGiven = it })
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Screen Time Summary", style = MaterialTheme.typography.titleMedium)
                Text(text = "Daily Limit: 2h 00m | Used: 45m")
                Text(text = "Schedules: School Mode (Active), Bedtime (21:00)")
            }
        }

        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "App Limit Status", style = MaterialTheme.typography.titleMedium)
                Text(text = "Approved Whitelisted Apps: 12")
                Text(text = "Blocked Apps: 3")
            }
        }

        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Location Sharing & Safe Zones", style = MaterialTheme.typography.titleMedium)
                Text(text = "GPS Sharing: Active (Foreground Notification)")
                Text(text = "Active Geofence Zones: Home (Safe), School (Safe)")
            }
        }

        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Battery Status", style = MaterialTheme.typography.titleMedium)
                Text(text = "Battery Level: 85% (Charging)")
                Text(text = "WorkManager Monitoring: Operational")
            }
        }
    }
}
