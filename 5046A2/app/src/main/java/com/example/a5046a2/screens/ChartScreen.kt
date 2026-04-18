package com.example.a5046a2.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ChartScreen() {
    val stepData = listOf(8500f, 6200f, 9100f, 7300f, 5400f, 8000f, 7600f)
    val heartData = listOf(72f, 68f, 80f, 75f, 70f, 74f, 71f)
    val labels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Health Trends", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // Step Count Chart
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("7-Day Step Count", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                SimpleLineChart(data = stepData, color = Color(0xFF4CAF50))
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    labels.forEach { Text(it, style = MaterialTheme.typography.labelSmall) }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Heart Rate Chart
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("7-Day Heart Rate", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                SimpleLineChart(data = heartData, color = Color(0xFFE91E63))
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    labels.forEach { Text(it, style = MaterialTheme.typography.labelSmall) }
                }
            }
        }
    }
}

@Composable
fun SimpleLineChart(data: List<Float>, color: Color) {
    val maxVal = data.max()
    val minVal = data.min()

    Canvas(modifier = Modifier.fillMaxWidth().height(120.dp)) {
        val stepX = size.width / (data.size - 1)
        val points = data.mapIndexed { index, value ->
            val x = index * stepX
            val y = size.height - ((value - minVal) / (maxVal - minVal)) * size.height
            Offset(x, y)
        }
        for (i in 0 until points.size - 1) {
            drawLine(color = color, start = points[i], end = points[i + 1], strokeWidth = 4f)
        }
        points.forEach { drawCircle(color = color, radius = 8f, center = it) }
    }
}