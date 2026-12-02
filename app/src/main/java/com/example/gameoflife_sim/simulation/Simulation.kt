package com.example.gameoflife_sim.simulation

import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sqrt

class Simulation {
    val boardsize = 25
    val board = mutableStateOf(Array(boardsize) {
        BooleanArray(boardsize) })

    val targetBrightness = Array(boardsize) {
        FloatArray(boardsize) }

    val displayBrightness = Array(boardsize) {
        FloatArray(boardsize) }

    val particles = mutableListOf<Particle>()

    var nextBoard = Array(boardsize) { BooleanArray(boardsize) }

    val frame = mutableIntStateOf(0)

    val state = mutableStateOf(State.SEEDING)

   fun GameofLife(scope: CoroutineScope): Job {
        return scope.launch {
                //println("recompose ${frame.intValue}")

                while (isActive) {
                    when (state.value) {
                        State.RUNNING -> {

                            //val start = System.nanoTime()
                            nextBoard = nextGeneration(
                                board.value, targetBrightness
                            )

                            calculateBrightness(
                                board.value,
                                nextBoard,
                                targetBrightness
                            )

                            board.value = nextBoard

                            //println((System.nanoTime() - start) / 1_000_000f)
                            delay(200)

                            if (averageBrightness(targetBrightness) < 0.01f) {
                                delay(1000)
                                state.value = State.SEEDING
                            }
                        }

                        State.SEEDING -> {
                            val startboard = Array(boardsize) {
                                BooleanArray(boardsize) {
                                    Math.random() < 0.01
                                }
                            }

                            val center = boardsize / 2
                            val pstart = boardsize / 2f

                            val preparticles = mutableListOf<Particle>()

                            for (i in 0 until boardsize) {
                                for (j in 0 until boardsize) {
                                    if (startboard[i][j]) {
                                        val dx = i - pstart
                                        val dy = j - pstart

                                        val length = sqrt(dx * dx + dy * dy)

                                        if (length > 0) {
                                            preparticles.add(
                                                Particle(
                                                    pstart,
                                                    pstart,
                                                    dx / length,
                                                    dy / length,
                                                    Pair(i, j)
                                                )
                                            )
                                        }
                                    }
                                }
                            }

                            preparticles.shuffle()

                            //println("preparticles=${preparticles.size}")


                            clearBrightness(targetBrightness)

                            //var i = 0
                            //var j = -1

                            for (k in 0..9) {
                                delay(100)
                                targetBrightness[center][center] += 0.2f
                                targetBrightness[center + 1][center] += 0.1f
                                targetBrightness[center - 1][center] += 0.1f
                                targetBrightness[center][center - 1] += 0.1f
                                targetBrightness[center][center + 1] += 0.1f
                            }

                            clearBrightness(targetBrightness)

                            for (phase in 0..1) {

                                if (phase == 0) {
                                    board.value = startboard
                                } else {
                                    preparticles.clear()

                                    board.value = generateClusters(startboard, preparticles)

                                    preparticles.shuffle()
                                    //println("clusterparticles=${preparticles.size}")
                                }


                                while (true) {

                                    //val start = System.nanoTime()

                                    for (yurr in 0..1 + 5 * phase) {
                                        if (preparticles.isNotEmpty()) {
                                            particles.add(
                                                preparticles.removeAt(
                                                    preparticles.lastIndex
                                                )
                                            )
                                        }
                                    }

                                    for (speed in 0..1) {
                                        moveParticles(
                                            particles,
                                            displayBrightness
                                        )
                                    }

                                    delay(100)

                                    //println(particles.size)


                                    for (i in displayBrightness.indices) {
                                        for (j in displayBrightness[0].indices) {
                                            if (targetBrightness[i][j] != 0f) {
                                                displayBrightness[i][j] = 1f
                                            }
                                        }
                                    }

                                    particles.removeAll { p ->

                                        val arrived = (
                                                p.x - p.target.first) * p.vx > 0 ||
                                                (p.y - p.target.second) * p.vy > 0

                                        if (arrived) {
                                            targetBrightness[
                                                p.target.first][
                                                p.target.second] = 1f
                                        }

                                        arrived
                                    }

                                    //println((System.nanoTime() - start) / 1_000_000f)

                                    if (particles.isEmpty()) break
                                }
                            }

                            for (row in targetBrightness.indices) {
                                for (col in targetBrightness[0].indices) {
                                    if (startboard[row][col]) {
                                        board.value[row][col] = true
                                    }
                                    if (board.value[row][col]) {
                                        targetBrightness[row][col] = 1f
                                    } else {
                                        targetBrightness[row][col] = 0f
                                    }
                                }
                            }

                            delay(100)

                            state.value = State.RUNNING
                        }
                    }
                }
        }
    }


    private fun generateClusters(startboard: Array<BooleanArray>,
                         particles: MutableList<Particle>
    ): Array<BooleanArray> {
        val board = Array(startboard.size) {
            BooleanArray(startboard.size)
        }
        for (row in startboard.indices) {
            for (col in startboard[0].indices) {
                if (startboard[row][col]) {
                    for (i in -3..3) {
                        for (j in -3..3) {
                            val distance = abs(i) + abs(j)
                            val spreadprob = when {
                                distance == 0 -> 1.0
                                distance <= 2 -> 0.4
                                distance <= 4 -> 0.2
                                else -> 0.1
                            }
                            if (row+i in board.indices && col+j in board[0].indices) {
                                if (Math.random() < spreadprob) {
                                    board[row + i][col + j] = true

                                    val dx = i.toFloat()
                                    val dy = j.toFloat()

                                    val length = sqrt(dx * dx + dy * dy)*5

                                    if (length > 0) {

                                        particles.add(
                                            Particle(
                                                row.toFloat(),
                                                col.toFloat(),
                                                dx / length,
                                                dy / length,
                                                Pair(row + i, col + j)
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return board
    }

    fun clearBrightness(brightness: Array<FloatArray>) {
        for (i in brightness.indices) {
            for (j in brightness[i].indices) {
                brightness[i][j] = 0f
            }
        }
    }

    private fun countneighbors(board: Array<BooleanArray>, row: Int, col: Int): Int {
        var neighbors = 0
        var checkrow = 0
        var checkcol = 0
        for (i in -1..1) {

            checkrow = row + i
            when (checkrow) {
                -1 -> checkrow++
                board[0].size -> checkrow--
                else -> checkrow
            }

            for (j in -1..1) {

                checkcol = col + j
                when (checkcol) {
                    -1 -> checkcol++
                    board[0].size -> checkcol--
                    else -> checkcol
                }

                if (board[checkrow][checkcol])
                    if (i != 0 || j != 0)
                        neighbors++
            }
        }

        return neighbors
    }

    fun nextGeneration(
        board: Array<BooleanArray>,
        targetBrightness: Array<FloatArray>
    ): Array<BooleanArray> {

        var neighbors = 0
        val nextboard = Array(board.size) {
            BooleanArray(board[0].size)
        }

        for (i in board.indices) {
            for (j in board[0].indices) {

                neighbors = countneighbors(board, i, j)

                if (board[i][j])
                    if (neighbors in 2..3)
                        nextboard[i][j] = true
                    else
                        nextboard[i][j] = false
                else
                    if (neighbors == 3)
                        nextboard[i][j] = true
                    else
                        nextboard[i][j] = false
                if (nextboard[i][j] && board[i][j]
                    && targetBrightness[i][j] < 0.01)
                    nextboard[i][j] = false
            }
        }
        return nextboard
    }

    fun calculateBrightness(
        board: Array<BooleanArray>,
        nextBoard: Array<BooleanArray>,
        brightness: Array<FloatArray>
    ): Array<FloatArray> {
        for (i in board.indices) {
            for (j in board[0].indices) {
                if (nextBoard[i][j]) {
                    if (board[i][j] != nextBoard[i][j]) {
                        brightness[i][j] = 1.5f
                    }
                    else {
                        brightness[i][j] *= 0.9f
                    }
                }
                else {
                    brightness[i][j] *= 0.1f
                }
            }
        }
        return brightness
    }

    suspend fun updateGraphics() {
        for (i in targetBrightness.indices) {
            for (j in targetBrightness[0].indices) {
                displayBrightness[i][j] +=
                    0.2f * (targetBrightness[i][j] - displayBrightness[i][j])
            }
        }
    }

    fun averageBrightness( brightness: Array<FloatArray>
    ): Float {
        var sum = 0f
        for (row in brightness) {
            for (cell in row) {
                sum += cell
            }
        }
        return sum / (brightness.size * brightness[0].size)
    }

    private fun moveParticles(
        particles: List<Particle>,
        brightness: Array<FloatArray>
    ) {
        for (i in brightness.indices) {
            for (j in brightness.indices) {
                brightness[i][j] *= 0.85f
            }
        }
        for (p in particles) {

            p.x += p.vx
            p.y += p.vy

            val x = (p.x).roundToInt()
            val y = (p.y).roundToInt()

            if (x in brightness.indices && y in brightness.indices) {
                brightness[x][y] += //sqrt((p.x-boardsize/2f)*(p.x-boardsize/2f) +
                        //(p.y-boardsize/2f)*(p.y-boardsize/2f))/boardsize+0.1f
                    1f
            }
        }
    }

    fun restart() {
        state.value = State.SEEDING
    }
}