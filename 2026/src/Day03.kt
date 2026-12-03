fun main() {
    val input = readInput("Day03")
    val charToLookFor = '#'
    val mapOfIndicesOccurrence = mutableMapOf<Int, MutableList<Int>>()
    input.forEachIndexed { rowIndex, row ->
        mapOfIndicesOccurrence[rowIndex] = mutableListOf()
        row.forEachIndexed { colIndex, it ->
            if (it == charToLookFor) {
                mapOfIndicesOccurrence[rowIndex]?.add(colIndex)
            }
        }
    }

    var squares = 0
    mapOfIndicesOccurrence.forEach { (firstRow, firstRowColumns) ->
        mapOfIndicesOccurrence.forEach { (secondRow, secondRowColumns) ->
            if (secondRow > firstRow) {
                val sideLength = secondRow - firstRow
                firstRowColumns.forEach { column ->
                    if (secondRowColumns.contains(column) &&
                        firstRowColumns.contains(column + sideLength) &&
                        secondRowColumns.contains(column + sideLength)
                    ) {
                        squares++
                    }
                }
            }
        }
    }
    println("Part 1: $squares")

    val trees = mutableListOf<Pair<Int, Int>>()
    mapOfIndicesOccurrence.forEach { (row, columns) ->
        columns.forEach { column ->
            trees.add(row to column)
        }
    }
    var squaresAnyRotation = 0
    trees.forEach { firstTree ->
        trees.forEach { secondTree ->
            if (firstTree != secondTree) {
                val rowDifference = secondTree.first - firstTree.first
                val colDifference = secondTree.second - firstTree.second
                val thirdTree = (firstTree.first - colDifference) to (firstTree.second + rowDifference)
                val fourthTree = (secondTree.first - colDifference) to (secondTree.second + rowDifference)
                if (trees.contains(thirdTree) && trees.contains(fourthTree)) {
                    squaresAnyRotation++
                }
            }
        }
    }
    println("Part 2: ${squaresAnyRotation / 4}")
}
