package days

object Day01 : Day<Long, List<String>> {
    override val number: Int = 1
    override val expectedPart1Test: Long = 186276L
    override val expectedPart2Test: Long = 193050L
    override var useTestData = true
    override val debug = false

    override fun part1(input: List<String>): Long {
        val counts = inventoryCount(input)
            .takeLast(3)
        return counts.reduce { product, e -> product * e }.toLong()
    }

    override fun part2(input: List<String>): Long {
        val counts = inventoryCount(input)
            .take(3)
        return counts.reduce { product, e -> product * e }.toLong()
    }

    fun inventoryCount(input: List<String>):List<Int> = input
        .map { it.toInt() }
        .groupingBy { it }
        .eachCount()
        .toList()
        .sortedBy { (_, value) -> value }
        .map { it.first }
}

