/** 1.	Создать класс Employee, в конструкторе передать свойства имени,
 *  возраста и зарплаты. Создать список сотрудников, состоящий из 5 человек.
 *  Написать функции сортировки по именам, возрасту и зарплате.
 * */
fun main() {
    val personList = listOf<Person>(
        Person("Олег", 21, 20000),
        Person("Сергей", 28, 30000),
        Person("Наталья", 19, 12000),
        Person("Константин", 33, 48000),
        Person("Валентина", 32, 90000)
    )
    println(
        "По имени:\n ${personList.sortedWith(compareBy { it.name })}\n" +
                "По возрасту:\n ${personList.sortedWith(compareBy { it.age })}\n" +
                "По зарплате:\n ${personList.sortedWith(compareBy { it.profit })}\n"
    )
}

data class Person(val name: String, val age: Int, val profit: Int)