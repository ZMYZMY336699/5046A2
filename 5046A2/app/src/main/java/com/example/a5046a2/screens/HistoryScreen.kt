package com.example.a5046a2.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class HealthRecord(val date: String, val heartRate: Int, val steps: Int, val exercise: String)

@Composable
fun HistoryScreen(onEditClick: () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }

    val records = listOf(
        HealthRecord("14/04/2026", 72, 8500, "Running"),
        HealthRecord("13/04/2026", 68, 6200, "Walking"),
        HealthRecord("12/04/2026", 80, 9100, "Cycling"),
        HealthRecord("11/04/2026", 75, 7300, "Swimming"),
        HealthRecord("10/04/2026", 70, 5400, "Running")
    )

    val filtered = records.filter {
        it.date.contains(searchQuery, ignoreCase = true) ||
                it.exercise.contains(searchQuery, ignoreCase = true)
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("History", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search by date or exercise") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(filtered) { record ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(record.date, style = MaterialTheme.typography.titleSmall)
                            Text("❤️ ${record.heartRate} bpm  👟 ${record.steps} steps")
                            Text("🏃 ${record.exercise}")
                        }
                        IconButton(onClick = onEditClick) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit")
                        }
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete")
                        }
                    }
                }
            }
        }
    }
}