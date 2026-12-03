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

package com.lillicoder.adventofcode2026.day3

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Unit tests for [Day3].
 */
internal class Day3Test {
    private val day3 = Day3()

    @Test
    fun part1() {
        // Examples with one square
        val expectedOne = 1L

        val firstExample =
            """
            #...#
            .....
            .....
            .....
            #...#
            """.trimIndent()
        val firstActual = day3.part1(firstExample)
        assertEquals(expectedOne, firstActual)

        val secondExample =
            """
            .#..#
            .....
            .....
            .#..#
            .....
            """.trimIndent()
        val secondActual = day3.part1(secondExample)
        assertEquals(expectedOne, secondActual)

        val thirdExample =
            """
            .....
            .....
            .##..
            .##..
            .....
            """.trimIndent()
        val thirdActual = day3.part1(thirdExample)
        assertEquals(expectedOne, thirdActual)

        val fourthExample =
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """.trimIndent()
        val fourthActual = day3.part1(fourthExample)
        assertEquals(expectedOne, fourthActual)

        // Examples with two squares
        val expectedTwo = 2L

        val fifthExample =
            """
            #..#
            .##.
            .##.
            #..#
            """.trimIndent()
        val fifthActual = day3.part1(fifthExample)
        assertEquals(expectedTwo, fifthActual)

        val sixthExample =
            """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """.trimIndent()
        val sixthActual = day3.part1(sixthExample)
        assertEquals(expectedTwo, sixthActual)

        val seventhExample =
            """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """.trimIndent()
        val seventhActual = day3.part1(seventhExample)
        assertEquals(expectedTwo, seventhActual)

        val eighthExample =
            """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """.trimIndent()
        val eighthActual = day3.part1(eighthExample)
        assertEquals(expectedTwo, eighthActual)

        // Example with five squares
        val expectedFive = 5L
        val ninthExample =
            """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """.trimIndent()
        val ninthActual = day3.part1(ninthExample)
        assertEquals(expectedFive, ninthActual)

        // Example with 30 squares
        val expectedThirty = 30L
        val tenthExample =
            """
            #####
            #####
            #####
            #####
            #####
            """.trimIndent()
        val tenthActual = day3.part1(tenthExample)
        assertEquals(expectedThirty, tenthActual)
    }

    @Test
    fun part2() {
        // Examples with one square
        val expectedOne = 1L

        val firstExample =
            """
            #...#
            .....
            .....
            .....
            #...#
            """.trimIndent()
        val firstActual = day3.part2(firstExample)
        assertEquals(expectedOne, firstActual)

        val secondExample =
            """
            .#...
            ....#
            .....
            #....
            ...#.
            """.trimIndent()
        val secondActual = day3.part2(secondExample)
        assertEquals(expectedOne, secondActual)

        val thirdExample =
            """
            ..#..
            .....
            #...#
            .....
            ..#..
            """.trimIndent()
        val thirdActual = day3.part2(thirdExample)
        assertEquals(expectedOne, thirdActual)

        val fourthExample =
            """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
            """.trimIndent()
        val fourthActual = day3.part2(fourthExample)
        assertEquals(expectedOne, fourthActual)

        // Examples with six squares
        val expectedSix = 6L

        val fifthExample =
            """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
            """.trimIndent()
        val fifthActual = day3.part2(fifthExample)
        assertEquals(expectedSix, fifthActual)

        val sixthExample =
            """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
            """.trimIndent()
        val sixthActual = day3.part2(sixthExample)
        assertEquals(expectedSix, sixthActual)

        // Example with five squares
        val expectedFive = 5L
        val seventhExample =
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """.trimIndent()
        val seventhActual = day3.part2(seventhExample)
        assertEquals(expectedFive, seventhActual)

        // Example with 196 squares
        val expectedOneNinetySix = 196L
        val eighthExample =
            """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
            """.trimIndent()
        val eighthActual = day3.part2(eighthExample)
        assertEquals(expectedOneNinetySix, eighthActual)
    }
}
