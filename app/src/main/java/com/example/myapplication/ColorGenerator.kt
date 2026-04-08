package com.example.myapplication

import java.util.Random

fun generateRandomColor(random: Random = Random()): Int {
    val r = random.nextInt(256)
    val g = random.nextInt(256)
    val b = random.nextInt(256)
    return (0xFF shl 24) or (r shl 16) or (g shl 8) or b
}
