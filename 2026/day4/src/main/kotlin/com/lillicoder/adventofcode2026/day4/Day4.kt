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

package com.lillicoder.adventofcode2026.day4

import com.lillicoder.adventofcode.kotlin.io.Resources
import com.lillicoder.adventofcode2026.day4.Day4.Color.BLUE
import com.lillicoder.adventofcode2026.day4.Day4.Color.GREEN
import com.lillicoder.adventofcode2026.day4.Day4.Color.ORANGE
import com.lillicoder.adventofcode2026.day4.Day4.Color.RED
import com.lillicoder.adventofcode2026.day4.Day4.Color.VIOLET
import com.lillicoder.adventofcode2026.day4.Day4.Color.YELLOW
import java.util.EnumSet

fun main() {
    val day4 = Day4()
    val input = Resources.text("input.txt") ?: throw IllegalArgumentException("Could not open input.")
    println("[Part 1] The sum of all required barcode instructions lengths is ${day4.part1(input)}.")
    println("[Part 2] The length of required barcode instructions for the unified barcodes is ${day4.part2(input)}.")
}

class Day4 {
    fun part1(input: String) =
        input.lines().sumOf { barcode ->
            barcode.requiredInstructionsCount()
        }

    fun part2(input: String) = input.lines().joinToString("").requiredInstructionsCount()

    /**
     * Represents a color for a barcode.
     */
    private enum class Color(
        val code: Int,
    ) {
        /**
         * Unknown color. Has no impact on mixing.
         */
        UNKNOWN(0),
        RED(1 shl 0),
        ORANGE(1 shl 1),
        YELLOW(1 shl 2),
        GREEN(1 shl 3),
        BLUE(1 shl 4),
        VIOLET(1 shl 5),
    }

    /**
     * Determines the minium required number of instructions to produce this barcode.
     * @return Minium required number of instructions.
     */
    private fun String.requiredInstructionsCount(): Long {
        val existingColors =
            filter {
                it != '?'
            }.toCharArray().distinct().size

        // If there are no colors in the input, you can use any one color
        if (existingColors == 0) {
            return 1L
        }

        // We know there are at least n colors right now, check chunks in progression
        (existingColors..length).forEach { size ->
            // Split string into chunks of equal length; pad anything too short with a wildcard
            val chunks =
                chunked(size) {
                    it.padEnd(length = size, padChar = '?')
                }

            for (index in 0..<size) {
                // Get all the colors for a column
                val colors = chunks.map { it[index].toColor() }.toEnumSet()

                // Check colors; all columns must pass, if any fail move on
                when (colors.mix()) {
                    RED.code,
                    ORANGE.code,
                    YELLOW.code,
                    GREEN.code,
                    BLUE.code,
                    VIOLET.code,
                    Color.UNKNOWN.code,
                    -> Unit
                    else -> break // Multiple colors, move on to next chunk size
                }

                if (index == size - 1) {
                    // Last pass and nothing errored out, return
                    return size.toLong()
                }
            }
        }

        // Nothing matched, no possible pattern length
        return 0L
    }

    /**
     * Converts this [Char] to an equivalent [Color].
     * @return Color.
     */
    private fun Char.toColor() =
        when (this) {
            'r' -> RED
            'o' -> ORANGE
            'y' -> YELLOW
            'g' -> GREEN
            'b' -> BLUE
            'v' -> VIOLET
            else -> Color.UNKNOWN
        }

    /**
     * Converts this [Collection] to an equivalent [EnumSet].
     */
    private fun <T : Enum<T>> Collection<T>.toEnumSet() = EnumSet.copyOf(this)

    /**
     * Mixes all [Color] in this [Set] by performing a bitwise OR operation on each color's code.
     * @return Mix value.
     */
    private fun Set<Color>.mix() =
        fold(0) { accumulator, color ->
            accumulator or color.code
        }
}
