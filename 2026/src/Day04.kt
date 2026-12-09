fun main() {
    val input = readInput("Day04")

    println("Part 1: ${input.sumOf { minimumInstructions(it) }}")
    println("Part 2: ${minimumInstructions(input.joinToString(""))}")
}

fun minimumInstructions(barcode: String): Int =
    (1..barcode.length).first { instructionCount -> canBePrintedWith(barcode, instructionCount) }

fun canBePrintedWith(barcode: String, instructionCount: Int): Boolean {
    val instructions = mutableMapOf<Int, Char>()
    return barcode.withIndex()
        .filter { (_, color) -> color != '?' }
        .all { (position, color) -> instructions.getOrPut(position % instructionCount) { color } == color }
}
