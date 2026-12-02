package com.example.gameoflife_sim

import android.content.Context
import android.util.Log
import com.example.gameoflife_sim.glyph.GlyphRenderer
import com.example.gameoflife_sim.simulation.Simulation
import com.nothing.ketchum.GlyphMatrixFrame
import com.nothing.ketchum.GlyphMatrixManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class GameOfLifeService : GlyphMatrixService("GameOfLife") {

    private lateinit var renderer: GlyphRenderer
    private lateinit var bgScope: CoroutineScope

    private val simulation = Simulation()
    private var simulationJob: Job? = null
    private var renderJob: Job? = null

    override fun performOnServiceConnected(
        context: Context,
        glyphMatrixManager: GlyphMatrixManager
    ) {
        renderer = GlyphRenderer(applicationContext, glyphMatrixManager)
        bgScope = CoroutineScope(Dispatchers.Default)
        simulationJob = simulation.GameofLife(bgScope)
        renderloop()
        //renderer.lightpixel()
        /*
        val frame = GlyphMatrixFrame.Builder()
            .build(applicationContext)

        glyphMatrixManager.setMatrixFrame(frame.render())

         */
    }

    override fun performOnServiceDisconnected(
        context: Context
    ) {
        Log.d("GOL", "DISCONNECTED")
        simulationJob?.cancel()
        renderJob?.cancel()
        bgScope.cancel()
    }

    override fun onTouchPointLongPress() {
        simulation.restart()
    }

    private fun renderloop() {
        renderJob = bgScope.launch {

            while (isActive) {
                delay(33)
                simulation.updateGraphics()
                renderer.renderGame(
                    simulation.displayBrightness,
                    simulation.frame.intValue)


                Log.d(
                    "GOL",
                    "frame=${simulation.frame.intValue}"
                )
            }
        }
    }
}