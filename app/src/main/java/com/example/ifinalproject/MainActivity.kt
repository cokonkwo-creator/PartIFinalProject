package com.example.ifinalproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ifinalproject.ui.theme.IFinalProjectTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IFinalProjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ColorBoxApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ColorBoxApp(modifier: Modifier = Modifier) {
    var activeIndex by remember { mutableStateOf(-1) }
    var isRunning by remember { mutableStateOf(false) }
    var isRandom by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column {
            Row {
                ColorBox(Color.Red, activeIndex == 0)
                ColorBox(Color.Yellow, activeIndex == 1)
            }
            Row {
                ColorBox(Color.Blue, activeIndex == 2)
                ColorBox(Color.Green, activeIndex == 3)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            isRunning = !isRunning
            if (isRunning) {
                scope.launch {
                    var index = 0
                    while (isRunning) {
                        if (isRandom) {
                            index = (0..3).random()
                        }
                        activeIndex = index
                        delay(400)
                        activeIndex = -1
                        delay(200)
                        if (!isRandom) {
                            index++
                            if (index > 3) index = 0
                        }
                    }
                }
            }
        }) {
            Text(if (isRunning) "Stop" else "Start")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = isRandom,
                onCheckedChange = { isRandom = it }
            )
            Text("Random Mode")
        }
    }
}
@Composable
fun ColorBox(color: Color, isActive: Boolean) {
    Box(
        modifier = Modifier.size(120.dp).padding(8.dp).background(if (isActive) Color.Magenta else color)
    )
}


