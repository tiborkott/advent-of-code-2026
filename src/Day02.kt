import kotlin.collections.fold

fun main() {

    val input = readInput("Day02").single()

    fun distance(current: Char, target: Char): Int {
        val pattern = "roygbv"
        if(target == current){
            return pattern.count()
        }
        return (pattern.indexOf(target) - pattern.indexOf(current)).mod(pattern.count())
    }

    // Starting at a red waypoint, what distance would the program cause the robot to travel?
    fun part1(input: String): Int {
        var current = 'r'
        return input.fold(0) { sum, char -> sum + distance(current, char).also { current = char }}
    }

    // What distance would the rearranged program cause the robot to travel?
    fun part2(input: String): Int {
        var current = 'r'
        return input.toList()
            .sortedByDescending { distance('r', it) }
            .fold(0){ sum, char -> sum + distance(current, char).also { current = char }}
    }

    val (result1, duration1)  = measure { part1(input) }
    val (result2, duration2)  = measure { part2(input) }

    println("+-------------------------------------------")
    println("| Day 2: Fulminating Farmland")
    println("+-------------------------------------------")
    println("| Part 1 solution = $result1 (took $duration1 ms)")
    println("| Part 2 solution = $result2 (took $duration2 ms)")
    println("+-------------------------------------------")
}
