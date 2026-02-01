package com.example.lifedashboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.example.lifedashboard.ui.theme.LifeDashboardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            LifeDashboardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        var showInputBox by remember { mutableStateOf(false) }

                        if (showInputBox) {
                            InputBox()
                        } else {
                            AddGradeButton(onClick = { showInputBox = true })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AddGradeButton(onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text("Add Grade", fontSize = 20.sp)
    }
}

@Composable
fun InputBox() {
    var textState by remember { mutableStateOf("") }
    
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        OutlinedTextField(
            value = textState,
            onValueChange = { textState = it },
            label = { Text("Grade") }
        )
    }
}
