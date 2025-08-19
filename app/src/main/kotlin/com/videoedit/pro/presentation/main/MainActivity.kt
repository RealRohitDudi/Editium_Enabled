package com.videoedit.pro.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Scaffold
import com.videoedit.pro.presentation.common.theme.EditiumTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EditiumTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    Scaffold { padding ->
                        TimelineEditorScreen()
                    }
                }
            }
        }
    }
}
