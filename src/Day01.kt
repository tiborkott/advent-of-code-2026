
fun main() {

    val input = readInput("Day01")

    // What do you get if you multiply together the three IDs which appear most often?
    fun part1(): Int {
        /*
        val input = readInput("Day01")
        val ids = input.distinct()
        val map = ids.map { id -> id.toInt() to input.count{ it == id } }.sortedByDescending { it.second }
        val top1 = map[0].first
        val top2 = map[1].first
        val top3 = map[2].first
        return top1 * top2 * top3
        */
        return input.groupingBy { it }
            .eachCount()
            .toList()
            .sortedByDescending { it.second }
            .take(3)
            .fold(1) { acc, i -> acc * i.first.toInt()}
    }

    // What do you get if you multiply together the three IDs which appear least often?
    fun part2(): Int {
        /*
        val ids = input.distinct()
        val map = ids.map { id -> id.toInt() to input.count{ it == id } }.sortedBy { it.second }
        return map.take(3).fold(1) { acc, i -> acc * i.first }
        */
        return input.groupingBy { it }
            .eachCount()
            .toList()
            .sortedBy { it.second }
            .take(3)
            .fold(1) { acc, i -> acc * i.first.toInt()}
    }

    val (result1, duration1)  = measure { part1() }
    val (result2, duration2)  = measure { part2() }

    println("+-------------------------------------------")
    println("| Day 1: Dusty Shed")
    println("+-------------------------------------------")
    println("| Part 1 solution = $result1 (took $duration1 ms)")
    println("| Part 2 solution = $result2 (took $duration2 ms)")
    println("+-------------------------------------------")
}
