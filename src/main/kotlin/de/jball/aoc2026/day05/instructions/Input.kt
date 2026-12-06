package de.jball.aoc2026.day05.instructions

import de.jball.aoc2026.day05.Instruction

data class Input(val representation: String) : Instruction() {
	override fun invoke(input: String): String {
		if (input == "0") {
			return representation
		}
		return input + representation
	}
}
