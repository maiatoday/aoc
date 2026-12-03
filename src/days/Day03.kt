package days

import util.Point
import util.listFromGrid

object Day03 : Day<Long, List<String>> {
    override val number: Int = 3
    override val expectedPart1Test: Long = 1L
    override val expectedPart2Test: Long = 6L
    override var useTestData = true
    override val debug = false

    override fun part1(input: List<String>): Long {
        val trees = input.listFromGrid("#")
        val width = input.first().length
        val height = input.size
        val possible = possibleSquares(width, height)
        val squares = possible.filter { trees.containsAll(it) }
        return squares.size.toLong()
    }

    fun possibleSquares(width: Int, height: Int): Set<List<Point>> {
        val squares = mutableSetOf<List<Point>>()
        for (y in 0..(height - 2)) for (x in 0..(width - 2)) {
            for (s in 1..<width - x) {
                squares.add(Point(x, y).squareOf(s))
            }
        }
        return squares
    }

    fun Point.squareOf(s: Int): List<Point> =
        listOf(
            this,
            Point(this.x + s, this.y),
            Point(this.x, this.y + s),
            Point(this.x + s, this.y + s)
        )

    override fun part2(input: List<String>): Long {
        val trees = input.listFromGrid("#")
        val width = input.first().length
        val height = input.size
        val possible = possibleRotatedSquares(width, height)
        val squares = possible.filter { trees.containsAll(it) }
        return squares.size.toLong()
    }

    fun possibleRotatedSquares(width: Int, height: Int): Set<List<Point>> {
        val squares = mutableSetOf<List<Point>>()
        for (y in 0..(height - 2)) for (x in 0..(width - 2)) {
            for (s in 1..<width - x) for (r in 0..<height - y) {
                squares.add(Point(x, y).squareOf(s, r, width))
            }
        }
        return squares
    }

    fun Point.squareOf(s: Int, r: Int, guard: Int): List<Point> =
        if ((this.x - s < 0) || (this.y + r > guard) || (this.y + s + r > guard))
            emptyList()
        else
            listOf(
                this,
                Point(this.x + s, this.y + r), //??
                Point(this.x - s, this.y + r), //??
                Point(this.x, this.y + s + r) //??
            )
}

