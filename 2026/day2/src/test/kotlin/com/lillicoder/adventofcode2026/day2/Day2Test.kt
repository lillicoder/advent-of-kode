package com.lillicoder.adventofcode2026.day2

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Unit tests for [Day2].
 */
internal class Day2Test {
    private val day2 = Day2()
    
    @Test
    fun part1() {
        // obbvb
        val firstExpected = 16L
        val firstActual = day2.part1("obbvb")
        assertEquals(firstExpected, firstActual)

        // roygbv
        val secondExpected = 11L
        val secondActual = day2.part1("roygbv")
        assertEquals(secondExpected, secondActual)

        // vbgyor
        val thirdExpected = 30L
        val thirdActual = day2.part1("vbgyor")
        assertEquals(thirdExpected, thirdActual)

        // vvvvvv
        val fourthExpected = 35L
        val fourthActual = day2.part1("vvvvvv")
        assertEquals(fourthExpected, fourthActual)
    }
    
    @Test
    fun part2() {
        // input: rybryb
        // rearranged: rrbbyy
        val firstExpected = 32L
        val firstActual = day2.part2("rybryb")
        assertEquals(firstExpected, firstActual)

        // input: vrvbvg
        // rearranged: rvvvbg
        val secondExpected = 33L
        val secondActual = day2.part2("vrvbvg")
        assertEquals(secondExpected, secondActual)

        // input: groovyyoyo
        // rearranged: rvgyyyoooo
        val thirdExpected = 55L
        val thirdActual = day2.part2("groovyyoyo")
        assertEquals(thirdExpected, thirdActual)

        // input: roygbvroygbvroygbv
        // rearranged: rrrvvvbbbgggyyyooo
        val fourthExpected = 103L
        val fourthActual = day2.part2("roygbvroygbvroygbv")
        assertEquals(fourthExpected, fourthActual)
    }
}
