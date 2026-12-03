const val WAY_POINTS = "roygbv"

fun main() {
    fun part1(instruction: String): Int {
        var currentPosition = 'r'
        var stepsMade = 0
        instruction.forEach {
            val indexOfCurrentPosition = WAY_POINTS.indexOf(currentPosition)
            val indexOfNextPosition = WAY_POINTS.indexOf(it)
            val steps =
                if (indexOfNextPosition > indexOfCurrentPosition) {
                    indexOfNextPosition - indexOfCurrentPosition
                } else {
                    WAY_POINTS.length - (indexOfCurrentPosition - indexOfNextPosition)
                }
            stepsMade += steps
            currentPosition = it
        }
        return stepsMade
    }

    fun part2(instruction: String): Int {
        val remaining = IntArray(WAY_POINTS.length)
        instruction.forEach { remaining[WAY_POINTS.indexOf(it)]++ }
        var current = 0
        var stepsMade = 0
        repeat(instruction.length) {
            val k = WAY_POINTS.indices.first { remaining[(current - it + WAY_POINTS.length) % WAY_POINTS.length] > 0 }
            current = (current - k + WAY_POINTS.length) % WAY_POINTS.length
            remaining[current]--
            stepsMade += WAY_POINTS.length - k
        }
        return stepsMade
    }

    val instruction = readInput("Day02")[0]
    println("Part 1: ${part1(instruction)}")
    println("Part 2: ${part2(instruction)}")
}
