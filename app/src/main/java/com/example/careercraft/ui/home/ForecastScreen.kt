package com.example.careercraft.ui.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.careercraft.utils.AppState

// ----------------------------
// Forecast Screen (Simple Line Chart with Canvas)
// ----------------------------
@Composable
fun ForecastScreen(modifier: Modifier = Modifier, state: AppState) {
    val weekly by state.weekly.collectAsState()


    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("7-Day Commute Forecast", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Box(Modifier.fillMaxWidth().height(200.dp).background(MaterialTheme.colorScheme.surfaceVariant)) {
            SimpleLineChart(points = weekly.map { it.etaMin })
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            weekly.forEach { Text(it.day, Modifier.weight(1f), textAlign = TextAlign.Center) }
        }
        ElevatedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                val max = weekly.maxByOrNull { it.etaMin }
                val min = weekly.minByOrNull { it.etaMin }
                Text("AI Insights", fontWeight = FontWeight.SemiBold)
                Text("Worst day: ${max?.day} (~${max?.etaMin} min). Best: ${min?.day} (~${min?.etaMin} min).")
                Text("Tip: Leaving 15 min earlier on ${max?.day} may reduce delays.")
            }
        }
    }
}

@Composable
fun SimpleLineChart(points: List<Int>, modifier: Modifier = Modifier) {
    if (points.isEmpty()) return
    val primaryColor = colorScheme.primary // Or just pass it as a parameter
    Canvas(modifier = Modifier.fillMaxSize()) {
        val maxVal = (points.maxOrNull() ?: 1).toFloat()
        val minVal = (points.minOrNull() ?: 0).toFloat()
        val range = (maxVal - minVal).takeIf { it > 0f } ?: 1f
        val stepX = size.width / (points.size - 1).coerceAtLeast(1)
        val path = Path()
        points.forEachIndexed { idx, v ->
            val x = idx * stepX
            val norm = (v - minVal) / range
            val y = size.height - (norm * size.height)
            if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(
            path = path,
            color = primaryColor, // Use the variable read from the Composable scope
            style = Stroke(
                width = 6f,
                cap = StrokeCap.Round
            )
        )
    }
}


// ----------------------------
// Helpers
// ----------------------------
@Composable
fun FlowRow(
    modifier: Modifier = Modifier,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    content: @Composable () -> Unit
) {
// Minimal FlowRow without Accompanist dependency
    Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = horizontalArrangement) { content() }
}