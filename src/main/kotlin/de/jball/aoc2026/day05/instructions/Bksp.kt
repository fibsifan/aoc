package de.jball.aoc2026.day05.instructions

import de.jball.aoc2026.day05.Instruction

data object Bksp : Instruction() {
	override fun invoke(input: String): String {
		return if (input.length > 1) {
			input.substring(0, input.length - 1)
		} else {
			"0"
		}
	}
}
