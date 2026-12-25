package com.ffcheat.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var enabled by remember { mutableStateOf(false) }
            Column(
                Modifier.fillMaxSize()
                    .background(Color(0xFF0B0614))
                    .padding(24.dp)
            ) {
                Text("FF CHEAT", color = Color(0xFFB66CFF), fontSize = 30.sp)
                Spacer(Modifier.height(25.dp))
                Text("PURPLE EDITION", color = Color.White)
                Spacer(Modifier.height(20.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF241438)
                    ),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Row(
                        Modifier.fillMaxWidth().padding(18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Aim guide DEMO", color = Color.White)
                        Switch(enabled, { enabled = it })
                    }
                }
                Spacer(Modifier.height(20.dp))
                Text(
                    "DEMO MODE — игра не изменяется",
                    color = Color(0xFFB66CFF)
                )
            }
        }
    }
}
