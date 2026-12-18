package com.sherov.pz8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sherov.pz8.ui.ClockScreen
import com.sherov.pz8.ui.theme.Pz8Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pz8Theme {
                ClockScreen()
            }
        }
    }
}
