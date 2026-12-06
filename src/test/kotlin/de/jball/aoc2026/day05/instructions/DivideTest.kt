package de.jball.aoc2026.day05.instructions

import kotlin.test.Test
import kotlin.test.assertEquals


class DivideTest {
	@Test
	fun apply() {
		assertEquals("2", Divide(7).invoke("16"))
	}

	@Test
	fun divideToLessThanOne() {
		assertEquals("0", Divide(7).invoke("6"))
	}
}
