package com.example.composedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.composedemo.ui.theme.ComposeDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeDemoTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(modifier = Modifier.padding(16.dp)) {

        // === СЧЁТЧИК КЛИКОВ (Уроки 6, 8, 10) ===
        var count by remember { mutableStateOf(0) }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Клики: $count",
                color = Color(0xFF6750A4),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier
                    .clickable { count++ }
                    .padding(8.dp)
            )

            Text(
                text = "← нажми",
                color = Color.Gray,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        // === CHECKBOX (Урок 7) ===
        var checked by remember { mutableStateOf(false) }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked, onCheckedChange = { checked = it })
            Text("Показать текст")
        }
        if (checked) Text("Доп. текст виден!")

        Spacer(Modifier.height(24.dp))

        // === TEXTFIELD (Урок 7) ===
        var text by remember { mutableStateOf("") }
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Введите текст") }
        )
        Text("Вы ввели: $text")

        Spacer(Modifier.height(24.dp))

        // === REMEMBER С KEY (Урок 9) ===
        var uppercase by remember { mutableStateOf(false) }
        val formatter = remember(uppercase) {
            if (uppercase) { value: Int -> "$value (UPPER)" }
            else { value: Int -> "$value (lower)" }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = uppercase, onCheckedChange = { uppercase = it })
            Text("UPPERCASE режим")
        }
        Text("Счётчик: ${formatter(count)}")
    }
}