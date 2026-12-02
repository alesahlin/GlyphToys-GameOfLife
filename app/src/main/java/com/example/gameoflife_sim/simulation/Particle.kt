package com.example.gameoflife_sim.simulation

data class Particle (
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    var target: Pair<Int, Int>
)
