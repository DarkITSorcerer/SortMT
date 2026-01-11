/** 2.	Дана матрица целых чисел размерностью 3х4. Отсортировать ее строки по возрастанию.
 * */
fun main() {
    val matrix = arrayOf(
        arrayOf(5,6,7,8),
        arrayOf(1,2,3,4),
        arrayOf(9,1,2,3)
    )
    val result = matrix.sortedWith(compareBy { it.first() })
   result.contentToString()
}

fun <T> List<Array<T>>.contentToString() {
    for (i in this) {
        for (j in i) {
            print(j)
        }
        println()
    }
}


