package de.jball.aoc2026.day05.instructions

import kotlin.test.Test
import kotlin.test.assertEquals

class BkspTest {
	@Test
	fun apply() {
		assertEquals("123", Bksp.invoke("1234"))
	}

	@Test
	fun applyToSingleDigit() {
		assertEquals("0", Bksp.invoke("1"))
	}
}
