package com.lillicoder.adventofcode2026.day1

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Unit tests for [Day1].
 */
internal class Day1Test {
    private val input =
        """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
        """.trimIndent().lines()
    private val day1 = Day1()

    @Test
    fun part1() {
        val expected = 186276L
        val actual = day1.part1(input)
        assertEquals(expected, actual)
    }

    @Test
    fun part2() {
        val expected = 193050L
        val actual = day1.part2(input)
        assertEquals(expected, actual)
    }
}
