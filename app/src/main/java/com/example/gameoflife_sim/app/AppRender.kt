package com.example.gameoflife_sim.app

import android.R
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import com.example.gameoflife_sim.simulation.Simulation
import com.example.gameoflife_sim.simulation.State


fun DrawScope.drawBoard(simulation: Simulation, frame: Int) {

    val cellsize = size.width / simulation.boardsize


    for (i in 0 until simulation.boardsize) {
        for (j in 0 until simulation.boardsize) {


            val b = simulation.displayBrightness[i][j]

            drawRect(
                color = Color(
                    b, b, b, alpha = 0.7f
                ),
                topLeft = Offset(
                    i * cellsize,
                    j * cellsize
                ),
                size = Size(
                    cellsize,
                    cellsize
                )
            )
            drawCircle(
                color = Color(
                    b, b, b
                ),
                center = Offset(
                    (i + 0.5f) * cellsize,
                    (j + 0.5f) * cellsize
                ),
                radius = cellsize / 2.5f
            )
        }

    }
}