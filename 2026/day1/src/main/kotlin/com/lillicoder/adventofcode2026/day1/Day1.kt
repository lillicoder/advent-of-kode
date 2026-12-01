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
