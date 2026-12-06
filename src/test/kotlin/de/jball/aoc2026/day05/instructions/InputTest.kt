package de.jball.aoc2026.day05.instructions

import kotlin.test.Test
import kotlin.test.assertEquals

class InputTest {
	@Test
	fun apply() {
		assertEquals("1234", Input("4").invoke("123"))
	}

	@Test
	fun applyTo0() {
		assertEquals("4", Input("4").invoke("0"))
	}
}
