package de.jball.aoc2026.day02

import de.jball.AdventOfCodeDay

class Day02(test: Boolean = false): AdventOfCodeDay<Int>(test, expected1 = 16, expected2 = 193050) {
	override fun part1(): Int {
		val program = input[0].map { Color.forKey(it.toString()) }

		return program
			.fold(Pair(Color.Red, 0)) { [currentColor, distance], nextColor ->
				Pair(nextColor, distance + currentColor.next(nextColor)) }
            .second
	}

	override fun part2(): Int {
		TODO("Not yet implemented")
	}
}

fun main() {
	Day02().run()
}
