package com.example.gameoflife_sim

import android.content.Context
import android.util.Log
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
import kotlin.time.Duration.Companion.milliseconds

class GameOfLifeService : GlyphMatrixService("GameOfLife") {
    private lateinit var bgScope: CoroutineScope
    private val simulation = Simulation()
    private val lightarray = IntArray(25 * 25)
    private var simulationJob: Job? = null
    private var renderJob: Job? = null

    override fun performOnServiceConnected(
        context: Context,
        glyphMatrixManager: GlyphMatrixManager
    ) {
        bgScope = CoroutineScope(Dispatchers.Default)
        simulationJob = simulation.GameofLife(bgScope)
        renderloop(applicationContext)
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

    private fun renderloop(appcontext: Context) {
        renderJob = bgScope.launch {

            while (isActive) {
                delay(33.milliseconds)
                simulation.updateGraphics()
                for (i in 0 until 25 * 25) {
                    lightarray[i] = (simulation.displayBrightness[i % 25][i / 25] * 3000).toInt()
                }

                val gf = GlyphMatrixFrame.Builder().addLow(lightarray).build(appcontext)

                glyphMatrixManager?.setMatrixFrame(gf.render())
            }
        }
    }
}