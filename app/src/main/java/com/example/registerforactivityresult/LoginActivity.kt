package com.example.registerforactivityresult

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val username = intent.getStringExtra(USERNAME_KEY)
        val password = intent.getStringExtra(PASSWORD_KEY)

        setContent {
            var resultMessage by remember { mutableStateOf("") }

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Verifying credentials...")
                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = {
                        val success = username == "Luis Steban" && password == "1234"

                        val resultIntent = Intent().apply {
                            putExtra(LOGIN_RESULT, success)
                        }
                        setResult(Activity.RESULT_OK, resultIntent)
                        finish()
                    }) {
                        Text("Validate")
                    }
                }
            }
        }
    }
}
