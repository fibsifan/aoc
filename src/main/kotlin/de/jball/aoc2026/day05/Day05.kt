package de.jball.aoc2026.day05

import de.jball.AdventOfCodeDay
import de.jball.aoc2026.day05.instructions.NoOp

class Day05(test: Boolean = false): AdventOfCodeDay<Int>(test, 4268, 35332647) {
	val instructions = input[0].split(" ").map { Instruction.parse(it) } + NoOp

	override fun part1(): Int {
		val threeExecutions = instructions.flatMap { instruction ->
			List(instructions.size) { instruction }
				.zip(instructions) { a, b -> b.andThen(a) }
		}.flatMap { compoundInstruction ->
			List(instructions.size) { compoundInstruction }
				.zip(instructions) { nextInstruction, compound -> compound.andThen(nextInstruction) }
		}

		return threeExecutions.map { it.invoke("0") }.toSet().sumOf { it.toInt() }
	}

	override fun part2(): Int {
		TODO("Not yet implemented")
	}
}

fun main() {
	Day05().run()
}
