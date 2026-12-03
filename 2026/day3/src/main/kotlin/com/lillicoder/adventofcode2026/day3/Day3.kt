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

import com.lillicoder.adventofcode.kotlin.grids.toGrid
import com.lillicoder.adventofcode.kotlin.io.Resources
import com.lillicoder.adventofcode.kotlin.math.Coordinates
import com.lillicoder.adventofcode.kotlin.math.to

fun main() {
    val day3 = Day3()
    val input = Resources.text("input.txt") ?: throw IllegalArgumentException("Could not read input.")
    println("[Part 1] The number of squares made of trees in the forest is ${day3.part1(input)}.")
    println("[Part 2] The number of squares (allowing rotations) made of trees in the forest is ${day3.part2(input)}.")
}

class Day3 {
    fun part1(input: String): Long {
        var squares = 0L

        val grid = input.toGrid()
        grid.rows().forEach { row ->
            row.forEachIndexed { startIndex, start ->
                if ("#" == start.value) {
                    // Found a #, check all subsequent # in this row to check for squares
                    for (nextIndex in (startIndex + 1)..<row.size) {
                        val next = row.getOrNull(nextIndex)
                        if ("#" == next?.value) {
                            // Found another #, check for a square with mirrored indexes
                            val distance = grid.distance(next, start)

                            // Check there is a # vertex edge length down from start
                            grid.coordinates(start)?.let { coordinates ->
                                val expected = coordinates.downBy(distance)
                                val vertex = grid.vertex(expected)
                                if ("#" != vertex?.value) continue
                            }

                            // Check there is a # vertex edge length down from next
                            grid.coordinates(next)?.let { coordinates ->
                                val expected = coordinates.downBy(distance)
                                val vertex = grid.vertex(expected)
                                if ("#" != vertex?.value) continue
                            }

                            // All checks passed, count the square
                            squares += 1L
                        }
                    }
                }
            }
        }

        return squares
    }

    fun part2(input: String): Long {
        var squares = 0L

        val grid = input.toGrid()
        val trees = grid.filter { "#" == it.value }.mapNotNull { grid.coordinates(it) }
        trees.forEachIndexed { currentIndex, current ->
            ((currentIndex + 1)..<trees.size).forEach {
                // If next node is to the left of current, use a counterclockwise rotation vector (-dy, dx)
                // If next node is to the right of (or aligned with) current, use a clockwise rotation vector (dy, -dx)
                val next = trees[it]
                val dx = current.x - next.x
                val dy = current.y - next.y

                val (xModifier, yModifier) =
                    if (dx > 0) {
                        // Counterclockwise rotation
                        (-1 * dy) to dx
                    } else {
                        // Clockwise rotation
                        dy to (-1 * dx)
                    }

                val expectedCurrent = (current.x + xModifier).to(current.y + yModifier)
                val expectedNext = (next.x + xModifier).to(next.y + yModifier)
                if ("#" == grid.vertex(expectedCurrent)?.value && "#" == grid.vertex(expectedNext)?.value) {
                    squares += 1L
                }
            }
        }

        return squares / 2L // Overcount because I'm not tracking previously checked squares, just divide
    }

    /**
     * Creates a new [Coordinates] whose second value is incremented by the given distance.
     * @return Coordinates.
     */
    private fun Coordinates.downBy(distance: Long) = copy(y = y + distance)
}
