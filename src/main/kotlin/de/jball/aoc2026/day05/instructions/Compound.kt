package de.jball.aoc2026.day05.instructions

import de.jball.aoc2026.day05.Instruction

data class Compound(val a: Instruction, val b: Instruction): Instruction() {
	override fun invoke(p1: String): String {
		return b.invoke(a.invoke(p1))
	}
}
