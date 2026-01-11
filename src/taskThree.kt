/** 3.	Дана матрица целых чисел размерностью 3х4.
 * Проверить, являются ли внутренние массивы матрицы пилообразными,
 * т.е. рядом с элементом массива находятся соседи большие или меньшие его.
 * Необходимо вывести количество пилообразных массивов и сами массивы.
 * */
fun main() {
    val matrix = arrayOf(
        arrayOf(5, 6, 7, 8),
        arrayOf(1, 2, 1, 4),
        arrayOf(9, 1, 2, 3)
    )
//    val comparatorType = Comparator { p1: Int, p2: Int -> p2 - p1 } // ПОЧЕМУ НЕ ПОЛУЧАЕТСЯ?
//    val sortedMatrix = matrix.sortedWith (comparatorType)
//}
    matrix.checkMatrix()
}

fun Array<Array<Int>>.checkMatrix() {
    var negativeCount = 0
    for (i in this.indices) {
        for (j in this[i].indices) {
            if (j == this[i].lastIndex - 1) break
            if (this[i][j + 1] - this[i][j] > 0) continue
            println("Массив с индексом $i не является пилообразным")
            ++negativeCount
            break
        }
    }
    if (negativeCount == 0) {
        println("Все массивы матрицы являются пилообразными")
    } else {
        println("Число массивов не являющихся пилообразными : $negativeCount")
    }
}
