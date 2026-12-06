package de.jball.aoc2026.day05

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

class Compound(val a: Instruction, val b: Instruction): Instruction() {
	override fun invoke(p1: String): String {
		return b.invoke(a.invoke(p1))
	}
}

data object Noop : Instruction() {
	override fun invoke(input: String): String {
		return input
	}
}

class Input(val representation: String) : Instruction() {
	override fun invoke(input: String): String {
		if (input == "0") {
			return representation
		}
		return input + representation
	}
}

data object Octal : Instruction() {
	override fun invoke(input: String): String {
		return String.format("%o", input.toInt())
	}
}

data object Bksp : Instruction() {
	override fun invoke(input: String): String {
		return if (input.length > 1) {
			input.substring(0, input.length - 1)
		} else {
			"0"
		}
	}
}

class Multiply(val factor: Int) : Instruction() {
	override fun invoke(input: String): String {
		return (input.toInt() * factor).toString()
	}
}

class Divide(val divider: Int) : Instruction() {
	override fun invoke(input: String): String {
		return (input.toInt() / divider).toString()
	}
}

class Replace(val source: String, val target: String): Instruction() {
	override fun invoke(input: String): String {
		return input.replace(source, target)
	}
}
