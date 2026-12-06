package de.jball.aoc2026.day05.instructions

import de.jball.aoc2026.day05.Instruction

data class Multiply(val factor: Int) : Instruction() {
	override fun invoke(input: String): String {
		return (input.toInt() * factor).toString()
	}
}
