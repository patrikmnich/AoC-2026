
private fun part1(input: List<String>): Int {
    val sorted = input
        .groupingBy{ it }
        .eachCount()
        .toList().sortedBy { it.second }
        .takeLast(3)

    return sorted[0].first.toInt() * sorted[1].first.toInt() * sorted[2].first.toInt()
}

private fun part2(input: List<String>): Int {
    val sorted = input
        .groupingBy{ it }
        .eachCount()
        .toList().sortedBy { it.second }
        .take(3)

    return sorted[0].first.toInt() * sorted[1].first.toInt() * sorted[2].first.toInt()
}

fun main() {
    val classLoader = Thread.currentThread().contextClassLoader
    val inputStream = classLoader.getResourceAsStream("day01.txt")

    val input: List<String> = inputStream.bufferedReader().readLines()

    println(part1(input))
    println(part2(input))
}