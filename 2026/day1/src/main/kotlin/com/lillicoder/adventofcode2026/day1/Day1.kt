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

import com.lillicoder.adventofcode.kotlin.io.Resources

fun main() {
    val day1 = Day1()
    val input = Resources.lines("input.txt") ?: throw IllegalArgumentException("Could not read input.")
    println("[Part 1] The product of the three most frequent IDs are ${day1.part1(input)}.")
    println("[Part 2] The product fo the three least frequent IDs are ${day1.part2(input)}.")
}

class Day1 {
    fun part1(input: List<String>) =
        input
            .frequency()
            .takeLast( // Last 3 are highest frequency IDs
                3,
            ).product()

    fun part2(input: List<String>) =
        input
            .frequency()
            .take( // First 3 are lowest frequency IDs
                3,
            ).product()

    /**
     * Gets a sorted [List] of [Pair] of the frequency of each element in this list.
     * @return Frequencies by value.
     */
    private fun List<String>.frequency() =
        groupingBy {
            it
        }.eachCount().toList().sortedBy {
            it.second
        }

    /**
     * Gets the product of all first elements in each [Pair] in this list. Each element is treated as a long.
     * @return Product.
     */
    private fun List<Pair<String, Int>>.product() =
        fold(1L) { accumulator, element ->
            accumulator * element.first.toLong()
        }
}
