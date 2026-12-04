package de.jball.aoc2026.day03

import de.jball.AdventOfCodeDay

class Day03(test: Boolean = false): AdventOfCodeDay<Int>(test, 5, 6) {
	private val trees = input.flatMapIndexed { lineNo, line ->
		line.mapIndexed { columnNo, sign ->
			if (sign == '#')
				Pair(columnNo, lineNo)
			else
				null
		}.filterNotNull()
	}

	override fun part1(): Int {
		return trees.sumOf { tree ->
			trees.filter { [otherColumn, otherLine] -> otherLine == tree.second && otherColumn > tree.first }
				.count { otherTree -> spanGridSquare(tree, otherTree) }
		}
	}

	override fun part2(): Int {
		return trees.sumOf { tree ->
			trees.filter { [otherColumn, otherLine] -> otherLine >= tree.second && otherColumn > tree.first }
			    .count { otherTree -> spanAnySquare(tree, otherTree) }
		}
	}

	private fun spanGridSquare(tree: Pair<Int, Int>, otherTree: Pair<Int, Int>): Boolean {
		val sideLength = tree.first - otherTree.first
		return trees.contains(Pair(tree.first, tree.second + sideLength)) && trees.contains(Pair(otherTree.first, otherTree.second + sideLength))
	}

	private fun spanAnySquare(treeA: Pair<Int, Int>, treeB: Pair<Int, Int>): Boolean {
		val dx = treeB.first - treeA.first
		val dy = treeB.second - treeA.second
		val treeC = Pair(treeB.first - dy, treeB.second + dx)
		val treeD = Pair(treeA.first - dy, treeA.second + dx)

		return trees.contains(treeC) && trees.contains(treeD)
	}
}

fun main() {
	Day03().run()
}
