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

import com.lillicoder.adventofcode.kotlin.io.Resources
import com.lillicoder.adventofcode.kotlin.text.splitNotEmpty

fun main() {
    val day2 = Day2()
    val input = Resources.text("input.txt") ?: throw IllegalArgumentException("Could not read input.")
    println("[Part 1] The distance traveled for the pattern is ${day2.part1(input)}.")
    println("[Part 2] The distance traveled for the rearranged pattern is ${day2.part2(input)}.")
}

class Day2 {
    fun part1(input: String): Long {
        // Distances for a given starting node and destination node are always the same, use a lookup table where:
        //     r = 0, o = 1, y = 2, g = 3, b = 4, v = 5
        val lookup =
            listOf(
                listOf(6, 1, 2, 3, 4, 5),
                listOf(5, 6, 1, 2, 3, 4),
                listOf(4, 5, 6, 1, 2, 3),
                listOf(3, 4, 5, 6, 1, 2),
                listOf(2, 3, 4, 5, 6, 1),
                listOf(1, 2, 3, 4, 5, 6),
            )

        var start = 0 // Always begin with an r node
        var distance = 0L
        input.forEach {
            val destination = it.toEncodedInt()
            distance += lookup[start][destination]
            start = destination
        }

        return distance
    }

    fun part2(input: String): Long {
        // Sort order values for the input cascade down using the r lookup row, so we need to sort by that row:
        //     r -> 6, v -> 5, b -> 4, g -> 3, y -> 2, o -> 1
        val lookup = listOf(6, 1, 2, 3, 4, 5)
        val sorted =
            input
                .splitNotEmpty("")
                .sortedByDescending {
                    lookup[it.toEncodedInt()]
                }.joinToString("")

        return part1(sorted) // Reuse solution from part 1, actual computation is the same
    }

    /**
     * Encodes this [Char] as an integer for use with the ROYGBV lookup table.
     * @return Encoded integer.
     * @throws IllegalArgumentException Thrown when this character is not one of r, o, y, g, b, or v.
     */
    private fun Char.toEncodedInt() =
        when (this) {
            'r' -> 0
            'o' -> 1
            'y' -> 2
            'g' -> 3
            'b' -> 4
            'v' -> 5
            else -> throw IllegalArgumentException("Char is not one of r, o, y, g, b, or v, cannot encode.")
        }

    /**
     * Encodes this [String] as an integer for use with the ROYGBV lookup table.
     * @return Encoded integer.
     * @throws IllegalArgumentException Thrown when this character is not one of r, o, y, g, b, or v.
     */
    private fun String.toEncodedInt() =
        when (this) {
            "r" -> 0
            "o" -> 1
            "y" -> 2
            "g" -> 3
            "b" -> 4
            "v" -> 5
            else -> throw IllegalArgumentException("String is not one of r, o, y, g, b, or v, cannot encode.")
        }
}
