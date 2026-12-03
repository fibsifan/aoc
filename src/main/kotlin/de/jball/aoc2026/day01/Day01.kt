package de.jball.aoc2026.day01

import de.jball.AdventOfCodeDay

class Day01(test: Boolean = false): AdventOfCodeDay<Int>(test, expected1 = 186276, expected2 = 193050) {
	val idCounts = input
		.groupingBy { it }
		.eachCount()

	val sortedIdCounts = idCounts
		.toList()
		.sortedBy { [_, count] -> count }

	override fun part1(): Int {

		return sortedIdCounts.reversed()
			.take(3)
			.map { it.first.toInt() }
			.reduceRight { e, acc -> acc * e }
	}

	override fun part2(): Int {
		return sortedIdCounts
			.take(3)
			.map { it.first.toInt() }
			.reduceRight { e, acc -> acc * e }
	}
}

fun main() {
	Day01().run()
}
