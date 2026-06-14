package com.example.apptracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.apptracker.ui.screens.NavegacaoPrincipal
import com.example.apptracker.ui.theme.AppTrackerTheme

// Ponto de entrada da aplicacao
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTrackerTheme {
                NavegacaoPrincipal()
            }
        }
    }
}
