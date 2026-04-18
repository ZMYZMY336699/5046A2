package com.example.a5046a2.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen() {
    var name by remember { mutableStateOf("John Doe") }
    var age by remember { mutableStateOf("25") }
    var stepGoal by remember { mutableStateOf("10000") }
    var notificationsEnabled by remember { mutableStateOf(true) }
    val exerciseOptions = listOf("Running", "Swimming", "Cycling", "Walking")
    val selectedExercises = remember { mutableStateListOf("Running", "Walking") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Profile", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = stepGoal,
            onValueChange = { stepGoal = it },
            label = { Text("Daily Step Goal") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text("Preferred Exercises", style = MaterialTheme.typography.titleMedium)
        exerciseOptions.forEach { exercise ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = selectedExercises.contains(exercise),
                    onCheckedChange = {
                        if (it) selectedExercises.add(exercise)
                        else selectedExercises.remove(exercise)
                    }
                )
                Text(exercise)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Exercise Reminders", style = MaterialTheme.typography.titleMedium)
            Switch(
                checked = notificationsEnabled,
                onCheckedChange = { notificationsEnabled = it }
            )
        }
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Profile")
        }
    }
}