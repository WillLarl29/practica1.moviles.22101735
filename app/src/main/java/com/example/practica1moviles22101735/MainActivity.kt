package com.example.practica1moviles22101735

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.practica1moviles22101735.presentation.navigation.AppNavigation
import com.example.practica1moviles22101735.ui.theme.Practica1moviles22101735Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica1moviles22101735Theme {
                AppNavigation()
            }
        }
    }
}
