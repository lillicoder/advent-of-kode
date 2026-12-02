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
