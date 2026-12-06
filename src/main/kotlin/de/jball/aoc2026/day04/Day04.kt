package de.jball.aoc2026.day04

import de.jball.AdventOfCodeDay

class Day04(test: Boolean = false): AdventOfCodeDay<Int>(test, 16, 16) {

	override fun part1(): Int {
		val barcodes = input1.map { Barcode(it) }
		return barcodes.sumOf { it.spanningInstructions() }
	}

	override fun part2(): Int {
		val monsterBarcode = Barcode(input2.joinToString(""))
		return monsterBarcode.spanningInstructions()
	}
}

fun main() {
	Day04().run()
}
