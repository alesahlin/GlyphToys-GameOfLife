package com.example.gameoflife_sim.glyph


import android.content.ComponentName
import android.content.Context
import com.nothing.ketchum.Glyph
import com.nothing.ketchum.GlyphMatrixFrame
import com.nothing.ketchum.GlyphMatrixManager


class GlyphRenderer (
    private val appcontext: Context,
    private val glyphmatrixmanager: GlyphMatrixManager){

    //private var connected = false
    val lightarray = IntArray(25*25)


    fun lightpixel() {
        //if (!connected) return

        val a = IntArray(25 * 25) { i -> i }

        val gf = GlyphMatrixFrame.Builder().addLow(a).build(appcontext)

        glyphmatrixmanager.setMatrixFrame(gf.render())
    }

    fun renderGame(display: Array<FloatArray>, trig: Int) {
        //if (!connected) return

        for (i in 0 until 25 * 25) {
            lightarray[i] = (display[i % 25][i / 25] * 3000).toInt()
        }

        val gf = GlyphMatrixFrame.Builder().addLow(lightarray).build(appcontext)

        glyphmatrixmanager.setMatrixFrame(gf.render())
    }
    /*
    fun init() {


        gm.init(object : GlyphMatrixManager.Callback {

            override fun onServiceConnected(p0: ComponentName?) {
                connected = gm.register(Glyph.DEVICE_23112)
                println("redo att visa")
            }

            override fun onServiceDisconnected(p0: ComponentName?) {
                connected = false
            }
        })


    }

    fun shutdown() {
        //if (!connected) return

        try {
            val empty = IntArray(25 * 25)

            glyphmatrixmanager.setAppMatrixFrame(empty)
            glyphmatrixmanager.turnOff()
            glyphmatrixmanager.closeAppMatrix()
            glyphmatrixmanager.unInit()

            println("GLYPH SHUTDOWN COMPLETE")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

         */


    }