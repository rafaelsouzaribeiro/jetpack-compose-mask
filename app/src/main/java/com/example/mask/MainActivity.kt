package com.example.mask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import com.example.mask.lib.MaskVisualTransformation
import com.example.mask.ui.theme.MaskTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaskTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    var data by remember { mutableStateOf("") }
                    var cnpj by remember { mutableStateOf("") }
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            TextField(
                                modifier = Modifier.padding(innerPadding),
                                value = data,
                                onValueChange = {
                                    if (it.length <= 8) {
                                        data = it
                                    }
                                },
                                label = { Text("DATA DE NASCIMENTO") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                visualTransformation = MaskVisualTransformation("##/##/####")
                            )

                            TextField(
                                modifier = Modifier.padding(innerPadding),
                                value = cnpj,
                                onValueChange = {
                                    if (it.length <= 14) {
                                        cnpj = it
                                    }
                                },
                                label = { Text("CNPJ") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                                visualTransformation = MaskVisualTransformation("#######/####-##")
                            )
                        }
                    }
                }
            }
        }
    }
}

