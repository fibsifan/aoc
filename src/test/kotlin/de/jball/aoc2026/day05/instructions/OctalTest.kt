package de.jball.aoc2026.day05.instructions

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class OctalTest {
	@Test
	fun applyOnce() {
		assertEquals("173", Octal.invoke("123"))
	}

	@Test
	fun applyTwice() {
		assertEquals("255", Octal.invoke("173"))
	}
}
