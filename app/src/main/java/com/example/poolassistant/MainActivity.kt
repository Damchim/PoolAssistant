package com.example.poolassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PoolAssistantApp() }
    }
}

@Composable
fun PoolAssistantApp() {
    var angle by remember { mutableFloatStateOf(45f) }
    var power by remember { mutableFloatStateOf(50f) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF101820)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Pool Assistant",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
                Spacer(Modifier.height(18.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .background(Color(0xFF654321), RoundedCornerShape(18.dp))
                        .padding(12.dp)
                ) {
                    Canvas(Modifier.fillMaxSize()) {
                        drawRoundRect(
                            color = Color(0xFF087A45),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(18f)
                        )

                        val center = Offset(size.width * 0.35f, size.height * 0.55f)
                        val cueRadius = 11f

                        drawCircle(Color.WHITE, cueRadius, center)

                        val radians = Math.toRadians(angle.toDouble())
                        val end = Offset(
                            center.x + cos(radians).toFloat() * size.width * 0.65f,
                            center.y - sin(radians).toFloat() * size.height * 0.65f
                        )

                        drawLine(
                            color = Color.Yellow,
                            start = center,
                            end = end,
                            strokeWidth = 3f,
                            pathEffect = PathEffect.dashPathEffect(
                                floatArrayOf(12f, 8f)
                            )
                        )

                        drawCircle(
                            Color(0xFFE53935),
                            13f,
                            Offset(size.width * 0.75f, size.height * 0.35f)
                        )
                        drawCircle(
                            Color(0xFFFFD54F),
                            13f,
                            Offset(size.width * 0.70f, size.height * 0.65f)
                        )
                    }
                }

                Spacer(Modifier.height(18.dp))

                Text("Угол: ${angle.toInt()}°", color = Color.White)
                Slider(
                    value = angle,
                    onValueChange = { angle = it },
                    valueRange = 0f..360f
                )

                Text("Сила: ${power.toInt()}%", color = Color.White)
                Slider(
                    value = power,
                    onValueChange = { power = it }
                )

                Text(
                    "Демонстрационный помощник. Траектория приблизительная.",
                    color = Color.LightGray
                )
            }
        }
    }
}
