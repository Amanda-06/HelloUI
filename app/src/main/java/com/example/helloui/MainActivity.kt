package com.example.helloui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ViewApp()
        }
    }
}

val DeepSpaceBlue = Color(0xFF1A237E)
val StardustCyan  = Color(0xFF00E5FF)
val DarkBackground = Color(0xFF121212)
val LightBackground = Color(0xFFF5F5F5)

@Composable
fun ViewApp() {
    var namaInput by remember { mutableStateOf("") }
    var pesanHasil by remember { mutableStateOf("") }
    var isDarkMode by remember { mutableStateOf(true) }

    val backgroundColor = if (isDarkMode) DarkBackground else LightBackground
    val textColor = if (isDarkMode) Color.White else Color.Black

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = backgroundColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isDarkMode) "Mode Gelap 🌙" else "Mode Terang ☀️",
                    color = textColor,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = isDarkMode,
                    onCheckedChange = { isDarkMode = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = StardustCyan,
                        checkedTrackColor = DeepSpaceBlue
                    )
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            OutlinedTextField(
                value = namaInput,
                onValueChange = { namaInput = it },
                label = { Text("Masukkan Nama Anda") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = StardustCyan,
                    unfocusedBorderColor = DeepSpaceBlue,
                    focusedLabelColor = StardustCyan,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor,
                    cursorColor = StardustCyan
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (namaInput.isBlank()) {
                        pesanHasil = "harap isi kolom nama terlebih dahulu."
                    } else {
                        pesanHasil = "Hello $namaInput!"
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DeepSpaceBlue,
                    contentColor = Color.White
                )
            ) {
                Text("Sapa", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(30.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 2.dp,
                        color = StardustCyan,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (pesanHasil.isEmpty()) " " else pesanHasil,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = textColor,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}