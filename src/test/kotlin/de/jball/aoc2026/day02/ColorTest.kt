package de.jball.aoc2026.day02

import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.assertEquals

class ColorTest {
	@MethodSource("testData")
	@ParameterizedTest
	fun next(start: Color, next: Color, expected: Int) {
		assertEquals(expected, start.next(next))
	}

	companion object {
		@JvmStatic
		fun testData(): Stream<Arguments> {
			return Stream.of(
				arguments(Color.Red, Color.Orange, 1),
				arguments(Color.Red, Color.Red, 6),
				arguments(Color.Violet, Color.Blue, 5),
			)
		}
	}
}
