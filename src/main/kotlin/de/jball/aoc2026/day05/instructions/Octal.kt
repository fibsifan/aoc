package de.jball.aoc2026.day05.instructions

import de.jball.aoc2026.day05.Instruction

data object Octal : Instruction() {
	override fun invoke(input: String): String {
		return String.format("%o", input.toInt())
	}
}
