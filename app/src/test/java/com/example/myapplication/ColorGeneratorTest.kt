package com.example.myapplication

import org.junit.Assert.*
import org.junit.Test
import java.util.Random

class ColorGeneratorTest {

    @Test
    fun generatedColor_hasFullAlpha() {
        val color = generateRandomColor()
        val alpha = (color ushr 24) and 0xFF
        assertEquals("Alpha must be 0xFF", 0xFF, alpha)
    }

    @Test
    fun generatedColor_redComponentInRange() {
        val color = generateRandomColor()
        val red = (color shr 16) and 0xFF
        assertTrue("Red must be in [0, 255]", red in 0..255)
    }

    @Test
    fun generatedColor_greenComponentInRange() {
        val color = generateRandomColor()
        val green = (color shr 8) and 0xFF
        assertTrue("Green must be in [0, 255]", green in 0..255)
    }

    @Test
    fun generatedColor_blueComponentInRange() {
        val color = generateRandomColor()
        val blue = color and 0xFF
        assertTrue("Blue must be in [0, 255]", blue in 0..255)
    }

    @Test
    fun generatedColor_withSameSeed_isDeterministic() {
        val color1 = generateRandomColor(Random(42))
        val color2 = generateRandomColor(Random(42))
        assertEquals("Same seed should produce same color", color1, color2)
    }

    @Test
    fun generatedColor_withDifferentSeeds_areDifferent() {
        val color1 = generateRandomColor(Random(1))
        val color2 = generateRandomColor(Random(9999))
        assertNotEquals("Different seeds should (almost certainly) produce different colors", color1, color2)
    }
}
