package com.example.a5046a2.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditRecordScreen(onSaveClick: () -> Unit) {
    var heartRate by remember { mutableStateOf("") }
    var stepCount by remember { mutableStateOf("") }
    var heartRateError by remember { mutableStateOf("") }
    var stepError by remember { mutableStateOf("") }

    // Dropdown state
    val exerciseTypes = listOf("Running", "Swimming", "Cycling", "Walking")
    var selectedExercise by remember { mutableStateOf("Running") }
    var dropdownExpanded by remember { mutableStateOf(false) }

    // DatePicker state
    val datePickerState = rememberDatePickerState()
    var showDatePicker by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp)
    ) {
        Text("Add Health Record", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        // Heart Rate field
        Text("Heart Rate (bpm)")
        OutlinedTextField(
            value = heartRate,
            onValueChange = {
                heartRate = it
                heartRateError = if (it.isEmpty()) "Heart rate is required" else ""
            },
            placeholder = { Text("e.g. 75") },
            isError = heartRateError.isNotEmpty(),
            supportingText = { if (heartRateError.isNotEmpty()) Text(heartRateError) },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Step Count field
        Text("Step Count")
        OutlinedTextField(
            value = stepCount,
            onValueChange = {
                stepCount = it
                stepError = if (it.isEmpty()) "Step count is required" else ""
            },
            placeholder = { Text("e.g. 5000") },
            isError = stepError.isNotEmpty(),
            supportingText = { if (stepError.isNotEmpty()) Text(stepError) },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Exercise Type Dropdown
        Text("Exercise Type")
        ExposedDropdownMenuBox(
            expanded = dropdownExpanded,
            onExpandedChange = { dropdownExpanded = it }
        ) {
            OutlinedTextField(
                value = selectedExercise,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded) },
                modifier = Modifier.fillMaxWidth().menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = dropdownExpanded,
                onDismissRequest = { dropdownExpanded = false }
            ) {
                exerciseTypes.forEach { type ->
                    DropdownMenuItem(
                        text = { Text(type) },
                        onClick = {
                            selectedExercise = type
                            dropdownExpanded = false
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        // Date Picker
        Text("Date")
        val selectedDateText = datePickerState.selectedDateMillis?.let {
            val sdf = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
            sdf.format(java.util.Date(it))
        } ?: run {
            val sdf = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
            sdf.format(java.util.Date())
        }

        OutlinedButton(
            onClick = { showDatePicker = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(selectedDateText)
        }

        if (showDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = { showDatePicker = false }) { Text("OK") }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onSaveClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Record")
        }
    }
}