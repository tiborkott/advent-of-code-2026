import kotlin.math.min

data class Forest(
    var size: Int = 0,
    var data: MutableList<MutableList<Char>> = mutableListOf()
){
    init {
        val input = readInput("Day03")
        size = input.size
        data = MutableList(size){ MutableList<Char>(size){'.'} }
        for (i in input.indices){
            for (j in input.indices){
                data[i][j] = input[i][j]
            }
        }
    }
}

fun Forest.squares(i: Int, j: Int): Int {
    var sum = 0
    for(side in 1..min(size-i-1,size-j-1)){
        if(
            data[i+side][j] == '#' &&
            data[i][j+side] == '#'&&
            data[i+side][j+side] == '#'
        ){
            sum++
        }
    }
    return sum
}

fun Forest.squaresRotated(i: Int, j: Int): Int {
    var sum = 0
    for(side in data.indices){
        for((first, second) in slopes(side)){
            // skip rotations hanging out of the forest
            if(
                (i+first !in data.indices) ||
                (j+second !in data.indices) ||
                (i-second !in data.indices) ||
                (j+first !in data.indices) ||
                (i+first-second !in data.indices) || 
                (j+second+first !in data.indices) 
            ){
                continue
            }
            if(
                data[i+first][j+second] == '#' &&
                data[i-second][j+first] == '#'&&
                data[i+first-second][j+second+first] == '#'
            ){
                sum++
            }
        }
    }
    return sum
}

fun slopes(size: Int): List<Pair<Int, Int>>{
    val slopes = mutableListOf<Pair<Int, Int>>()
    for (i in 0 until size) {
        slopes.add(Pair(i,size-i))
    }
    return slopes
}

fun main() {
    
    val forest = Forest()
    
    // How many squares does the map contain?
    fun part1(): Int {
        var sum = 0
        for (i in forest.data.indices){
            for (j in forest.data.indices){
                if(forest.data[i][j] == '#'){
                    sum += forest.squares(i,j)
                }
            }
        }
        return sum
    }

    // How many rotated squares does the map contain?
    fun part2(): Int {
        var sum = 0
        for (i in forest.data.indices){
            for (j in forest.data.indices){
                if(forest.data[i][j] == '#'){
                    sum += forest.squaresRotated(i,j)
                }
            }
        }
        return sum
    }

    val (result1, duration1)  = measure { part1() }
    val (result2, duration2)  = measure { part2() }
    
    println("+-------------------------------------------")
    println("| Day 3: Foggy Forest")
    println("+-------------------------------------------")
    println("| Part 1 solution = $result1 (took $duration1 ms)")
    println("| Part 2 solution = $result2 (took $duration2 ms)")
    println("+-------------------------------------------")
}
