package de.jball.aoc2026.day05

import de.jball.aoc2026.day05.instructions.Bksp
import de.jball.aoc2026.day05.instructions.Compound
import de.jball.aoc2026.day05.instructions.Divide
import de.jball.aoc2026.day05.instructions.Input
import de.jball.aoc2026.day05.instructions.Multiply
import de.jball.aoc2026.day05.instructions.Octal
import de.jball.aoc2026.day05.instructions.Replace

abstract class Instruction: (String) -> String {
	companion object {
		fun parse(representation: String): Instruction {
			val operation = Regex("^\\[([^]]+)]$").matchEntire(representation)?.groupValues?.get(1)!!

			if(operation == "oct") {
				return Octal
			} else if (operation == "bksp") {
				return Bksp
			} else if (operation.startsWith("*")) {
				return Multiply(factor = operation.substring(1).toInt())
			} else if (operation.startsWith("/")) {
				return Divide(divider = operation.substring(1).toInt())
			} else if (operation.contains("->")) {
				val [a, b] = operation.split("->")
				return Replace(a, b)
			} else if (operation.matches(Regex("^\\d+$"))) {
				return Input(operation)
			}
			throw IllegalArgumentException("Unknown operation $operation")
		}
	}

	fun andThen(other: Instruction): Instruction {
		return Compound(this, other)
	}
}

