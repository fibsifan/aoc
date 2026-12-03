package de.jball.aoc2026.day02

enum class Color(val key: String) {

	Red("r"),
	Orange("o"),
	Yellow("y"),
	Green("g"),
	Blue("b"),
	Violet("v");

	val sortOrder = (ordinal+5)%6;

	fun next(other: Color): Int {
		return (((other.ordinal - this.ordinal)+entries.size-1) % entries.size)+1
	}

	companion object {
		fun forKey(key: String): Color {
			return entries.find { it.key == key }!!
		}
	}
}
