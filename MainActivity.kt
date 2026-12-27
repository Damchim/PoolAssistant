package com.example.poolassistant
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.PI

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { Screen() } }
}
@Composable fun Screen() {
 var angle by remember { mutableFloatStateOf(35f) }
 var power by remember { mutableFloatStateOf(60f) }
 var cue by remember { mutableStateOf(Offset(.25f,.5f)) }
 var target by remember { mutableStateOf(Offset(.68f,.38f)) }
 MaterialTheme {
  Column(Modifier.fillMaxSize().background(Color(0xFF101820)).padding(16.dp)) {
   Text("POOL ASSISTANT", color=Color.White, style=MaterialTheme.typography.headlineSmall)
   Text("Перетащи шары по столу. Настрой примерный угол и силу.", color=Color.LightGray)
   Canvas(Modifier.fillMaxWidth().weight(1f).pointerInput(Unit) {
    detectDragGestures { change, _ ->
     change.consume()
     val p=Offset((change.position.x/size.width).coerceIn(.05f,.95f),(change.position.y/size.height).coerceIn(.08f,.92f))
     if ((p-cue).getDistance() < (p-target).getDistance()) cue=p else target=p
    }
   }) {
    drawRoundRect(Color(0xFF5D351F), Offset(size.width*.04f,size.height*.08f), Size(size.width*.92f,size.height*.84f), cornerRadius=androidx.compose.ui.geometry.CornerRadius(24f))
    drawRoundRect(Color(0xFF147A50), Offset(size.width*.07f,size.height*.12f), Size(size.width*.86f,size.height*.76f), cornerRadius=androidx.compose.ui.geometry.CornerRadius(16f))
    val c=Offset(cue.x*size.width,cue.y*size.height)
    val t=Offset(target.x*size.width,target.y*size.height)
    val a=angle*PI/180.0
    val end=Offset(c.x+cos(a).toFloat()*size.width*.6f,c.y-sin(a).toFloat()*size.height*.6f)
    drawLine(Color(0xFFFFE082),c,end,strokeWidth=3f)
    drawCircle(Color.White,11f,c); drawCircle(Color(0xFFE53935),12f,t)
   }
   Text("Угол: ${angle.toInt()}°",color=Color.White)
   Slider(angle,{angle=it},valueRange=0f..360f)
   Text("Сила: ${power.toInt()}%",color=Color.White)
   Slider(power,{power=it},valueRange=1f..100f)
   Text("Демо-схема. Не считывает экран и не управляет 8 Ball Pool.",color=Color.LightGray,style=MaterialTheme.typography.bodySmall)
  }
 }
}
