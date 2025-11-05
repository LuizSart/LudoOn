package br.com.luizcarlos.ludoon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.luizcarlos.ludoon.ui.screens.HomeScreen
import br.com.luizcarlos.ludoon.ui.theme.LudoOnTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LudoOnTheme {
                HomeScreen()
            }
        }
    }
}