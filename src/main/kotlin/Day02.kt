
val sequenceMap = mapOf(
    'r' to 0,
    'o' to 1,
    'y' to 2,
    'g' to 3,
    'b' to 4,
    'v' to 5,
)

fun calculateDistanceTraveled(input: String): Int {
    var traveled = 0
    var currentPos = 0
    for (next in input) {
        val nextPos = sequenceMap.getValue(next)

        val distance = if (nextPos < currentPos)
            sequenceMap.size - currentPos + nextPos
        else if (nextPos == currentPos)
            sequenceMap.size
        else
            nextPos - currentPos

        traveled += distance
        currentPos = nextPos
    }
    return traveled
}

private fun part1(input: String): Int {
    return calculateDistanceTraveled(input)
}

private fun part2(input: String): Int {
    val sorted = input
        .groupingBy{ it }
        .eachCount()
    val rearranged = StringBuilder()

    sorted.keys.find { it == sequenceMap.keys.first() }?.let { key ->
        rearranged.append(key.toString().repeat(sorted.getValue(key)))
    }

    sequenceMap
        .toList()
        .drop(1)
        .sortedByDescending { it.second }
        .forEach { (key, _) ->
            sorted.keys.find { it == key }
                ?.let { rearranged.append(key.toString().repeat(sorted.getValue(key))) }
        }

    return calculateDistanceTraveled(rearranged.toString())
}

fun main() {
    val classLoader = Thread.currentThread().contextClassLoader
    val inputStream = classLoader.getResourceAsStream("day02.txt")

    val input: String = inputStream
        .bufferedReader()
        .readText()

    println(part1(input))
    println(part2(input))
}