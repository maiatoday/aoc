package days

object Day02 : Day<Long, List<String>> {
    override val number: Int = 2
    override val expectedPart1Test: Long = 35L
    override val expectedPart2Test: Long = -1L
    override var useTestData = true
    override val debug = false

    override fun part1(input: List<String>): Long {
        var position = 0
        var current = 'r'
        for (marker in input.first()) {
            position += distanceToNextMarker(current, marker)
            current = marker
        }
        return position.toLong()
    }

    override fun part2(input: List<String>): Long {
        return -1L
    }

    val pattern = "roygbv"
    fun distanceToNextMarker(current:Char, next: Char):Int {
        val c = pattern.indexOf(current)
        val n = pattern.indexOf(next)
        val r = if (c == n) pattern.length
        else if (c > n) pattern.length - c + n
        else n - c
      //  println("current = $current, next = $next, r = $r")
        return r
    }
}


