package com.example.gameoflife_sim

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.gameoflife_sim.ui.theme.GameOfLifeSimTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GameOfLifeSimTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RenderGame(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


fun RenderGame(modifier: Modifier = Modifier) {
    return
}