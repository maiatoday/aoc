package days

import kotlin.collections.groupingBy

object Day02 : Day<Long, List<String>> {

    //region admin
    override val number: Int = 2
    override val expectedPart1Test: Long = 37L
    override val expectedPart2Test: Long = 55L
    override var useTestData = true
    override val debug = false
    //endregion

    //region Part 1
    override fun part1(input: List<String>): Long {
        var position = 0
        var current = 'r'
        for (marker in input.first()) {
            position += distanceToNextMarker(current, marker)
            current = marker
        }
        return position.toLong()
    }

    const val pattern = "roygbv"
    fun distanceToNextMarker(current: Char, next: Char): Int {
        val c = pattern.indexOf(current)
        val n = pattern.indexOf(next)
        val r = if (c == n) pattern.length
        else if (c > n) pattern.length - c + n
        else n - c
        return r
    }
    //endregion

    //region Part 2
    const val optimalSequence = "rvbgyo"
    override fun part2(input: List<String>): Long {
        val instructions = input.first()
            .toList()
            .groupingBy { it }
            .eachCount()
        var position = 0
        var previous = 'r'
        for (current in optimalSequence) {
            instructions[current]?.let {
                position += distanceToNextMarker(previous, current)
                position += (it - 1) * pattern.length
                previous = current
            }
        }
        return position.toLong()
    }
    //endregion
}


