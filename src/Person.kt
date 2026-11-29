data class Person(val name: String, var age: Int, var isMarried: Boolean)

class Rectangle(val height: Int, val width: Int) {
    val isSquare: Boolean
//        get() = height == width
        get() {
            return height == width
        }
}


fun main() {
    val person = Person("James", 32, true)

    val rectangle = Rectangle(4, 4)
    println(rectangle.isSquare)

    // 람다 활용
    val people = listOf(
        Person("James", 32, true),
        Person("Kameron", 42, true),
        Person("Sphilberg", 52, true),
        Person("Philip", 12, true),
    )

    println(people.maxByOrNull({person: Person -> person.age}))
    println(people.maxByOrNull { person: Person -> person.age })
    println(people.maxByOrNull { person -> person.age })
    println(people.maxByOrNull { it.age })
    println(people.maxByOrNull(Person::age)) // 단일 파라미터만 사용한느 람다식에서 활용 가능
}
