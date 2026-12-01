fun main() {
    val input = readInput("Day01-26")
    val map: MutableMap<Int,Int> = mutableMapOf()
    input.forEach {
        val value = it.toInt()
        if(map.containsKey(value)) {
            map[value] = map[value]!! + 1
        }else {
            map[value] = 1
        }
    }
    map.asSequence().toList()
        .asSequence()
        .sortedByDescending { (_, value) -> value }.take(3).map { it.key }.reduce { acc, i -> acc * i }.also { println("Part 1: $it") }

    map.asSequence().toList()
        .asSequence()
        .sortedByDescending { (_, value) -> value }.toList().takeLast(3).map { it.key }.reduce { acc, i -> acc * i }.also { println("Part 2: $it") }

}