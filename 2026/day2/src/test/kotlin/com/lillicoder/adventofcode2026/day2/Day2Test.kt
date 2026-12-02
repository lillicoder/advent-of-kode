/*
 * Copyright 2026 Scott Weeden-Moody
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this project except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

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
