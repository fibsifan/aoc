package de.jball.aoc2026.day05.instructions

import de.jball.aoc2026.day05.Instruction

data class Replace(val source: String, val target: String): Instruction() {
	override fun invoke(input: String): String {
		return input.replace(source, target)
	}
}
