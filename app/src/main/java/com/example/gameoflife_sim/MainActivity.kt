package com.example.gameoflife_sim

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
//import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.gameoflife_sim.app.drawBoard
import com.example.gameoflife_sim.ui.theme.GameOfLifeSimTheme
import com.example.gameoflife_sim.simulation.Simulation
import com.example.gameoflife_sim.simulation.State
import com.example.gameoflife_sim.glyph.GlyphRenderer
import kotlinx.coroutines.delay



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //startService(Intent(this, GameOfLifeService::class.java))

        //bindService(Intent(this, GameOfLifeService::class.java), connection, Context.BIND_AUTO_CREATE)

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


/*
@Composable
fun RenderGame(modifier: Modifier = Modifier) {

    val simulation = remember {
        Simulation() }

    //val renderer = remember { AppRender() }

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    /*
    val glyph = remember { GlyphRenderer(context) }

    LaunchedEffect(Unit) {
        //glyph.init()
        //glyph.renderGame(simulation.displayBrightness)
    }

    DisposableEffect(Unit) {
        onDispose {
            glyph.shutdown()
        }
    }

     */

    LaunchedEffect(Unit) {
        simulation.GameofLife()
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(33)

            simulation.updateGraphics()
            //glyph.renderGame(simulation.displayBrightness, simulation.frame.intValue)
            simulation.frame.intValue++
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    )

    Column {

        Canvas(modifier = modifier.fillMaxWidth().aspectRatio(1f)) {
            drawBoard(simulation, simulation.frame.intValue)
        }


    Button(onClick = {})
    {
        Text(
            "Bild ${simulation.frame.intValue}"
        )
    }
    Button(
        onClick = {
            simulation.state.value = State.SEEDING
        }
    ) {
        Text(
            "Börja om"
        )
    }
        Button(
            onClick = {
                //glyph.shutdown()
            }
        ) {
            Text(
                "Stäng av"
            )
        }
}
}




*/