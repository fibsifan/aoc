package de.jball.aoc2026.day02

import de.jball.AdventOfCodeDay

class Day02(test: Boolean = false): AdventOfCodeDay<Int>(test, expected1 = 16, expected2 = 33) {
	override fun part1(): Int {
		val program = input1[0].map { Color.forKey(it.toString()) }

		return program
			.fold(Pair(Color.Red, 0)) { [currentColor, distance], nextColor ->
				Pair(nextColor, distance + currentColor.next(nextColor)) }
            .second
	}

	override fun part2(): Int {
		val program = input2[0].map { Color.forKey(it.toString()) }

		val sortedProgram = program
			.groupingBy { it }
			.eachCount()
			.toList()
			.sortedByDescending { [color, _] -> color.sortOrder }

		return sortedProgram
			.fold(Pair(Color.Red, 0)) { [previousColor, currentCount], [nextColor, nextColorCount] ->
				val diffToNextColor = previousColor.next(nextColor)
				val nextColorHopDistance = (nextColorCount-1)*6
				Pair(nextColor,  currentCount + diffToNextColor + nextColorHopDistance)
			}.second
	}
}

fun main() {
	Day02().run()
}
