package de.jball.aoc2026.day04

data class Barcode(val barcode: String) {
	fun spanningInstructions(): Int {
		return (1..barcode.length).first { chunkSize ->
			allChunksEquivalent(barcode.chunked(chunkSize))
		}
	}

	private fun allChunksEquivalent(chunks: List<String>): Boolean {
		val wildcard = "?".repeat(chunks[0].length)
		return chunks.fold(Pair(wildcard, true)) { patternAndState, nextChunk ->
			if (!patternAndState.second || !canMatch(patternAndState.first, nextChunk)) {
				Pair(patternAndState.first, false)
			} else {
				Pair(combine(patternAndState.first, nextChunk), true)
			}
		}.second
	}

	private fun canMatch(establishedPattern: String, nextChunk: String): Boolean {
		return establishedPattern.zip(nextChunk).all { [a,b] ->
			a == '?' || b == '?' || a == b
		}
	}

	private fun combine(establishedPattern: String, nextChunk: String): String {
		return establishedPattern.zip(nextChunk).map { [a,b] ->
			if (b == '?') a else b
		}.joinToString("")
	}
}
