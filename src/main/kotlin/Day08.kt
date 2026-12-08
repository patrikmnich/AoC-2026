
private fun part1(seed: String, start: Int, length: Int): String {
    var step = 0
    var password = seed
    while (password.length < start + length) {
        val initialStep = step
        step++
        password += password.substring(initialStep, initialStep + step).reversed()
    }

    return password.drop(start - 1).take(length)
}

private fun part2() {
    // I'm sad to inform whoever is reading this, that I am not smart enough to solve part 2.
}

fun main() {
    val classLoader = Thread.currentThread().contextClassLoader
    val inputStream = classLoader.getResourceAsStream("day08-test.txt")

    val input: List<String> = inputStream
        .bufferedReader()
        .readLines()

    val seed = input
        .first()
        .split(" ")
        .last()
    val start = input[1]
        .split(" ")
        .last()
        .toInt()
    val length = input[2]
        .split(" ")
        .last()
        .toInt()

    println(part1(seed, start, length))
}