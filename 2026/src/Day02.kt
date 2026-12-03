fun main() {
    val instruction = readInput("Day02")[0]
    val wayPoints = "roygbv"
    var currentPosition = "r"
    var stepsMade = 0
    instruction.forEach {
        val indexOfCurrentPosition = wayPoints.indexOf(currentPosition)
        val indexOfNextPosition = wayPoints.indexOf(it)
        val steps =
            if (indexOfNextPosition > indexOfCurrentPosition) {
                indexOfNextPosition - indexOfCurrentPosition
            } else {
                wayPoints.length - (indexOfCurrentPosition - indexOfNextPosition)
            }
        stepsMade += steps
        currentPosition = it.toString()
    }
    println("Part 1: $stepsMade")
}
