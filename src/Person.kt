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
        Person("Kameron2", 42, true),
        Person("Sphilberg", 52, true),
        Person("Sphilberg2", 52, true),
        Person("Philip", 12, true),
        Person("Philip2", 12, true),
    )

    println(people.maxByOrNull({person: Person -> person.age}))
    println(people.maxByOrNull { person: Person -> person.age })
    println(people.maxByOrNull { person -> person.age })
    println(people.maxByOrNull { it.age })
    println(people.maxByOrNull(Person::age)) // 단일 파라미터만 사용한느 람다식에서 활용 가능

    // 컬렉션 API
    println(people.filter { it.age > 36 })

    println(
        people.filter { it.age > 36 }
            .map { "${it.name} 나이는 ${it.age}" }
    )

    println(
        people.filter { it.age > 36 }
            .map { Child2.ofDefaultAge(it.name, "No Family Name") }
    )

    println(
        people.filter { it.age > 36 }
            .map { Child2.ofDefaultAge(it.name, "No Family Name") }
            .any {it.subName == "Kameron"} // true (하나라도 조건에 맞는가?)
//            .all {it.subName == "Kameron"} // false (모두 조건에 맞는가?)
//            .count {it.subName == "Kameron"} // 1(조건에 맞는 원소의 개수를 구함)
//            .find {it.subName == "Kameron"} // Child2(subName=Kameron, familyName=No Family Name, age=0)(조건에 맞는 원소를 하나만 주거나, 없으면 null)
    )

    // 나이에 따라서 그루핑
    println(people.groupBy { it.age })

    // [[J, a, m, e, s], [K, a, m, e, r, o, n] ... ] 식으로 이중 리스트
    val result: List<List<Char>> = people.map { it.name }
        .map { it.toList() }
    println(result)

    // [J, a, m, e, s, K, a, m, e, r, o, ... ] 식으로 단일 리스트
    val result2: List<Char> = people.map { it.name }
//        .map { it.toList() }.flatten()
        .flatMap { it.toList() }
    println(result2)


    // sequence
    /* Java의 스트림과 같은 역할을 한다.
    * - sequence가 아닌 경우 모든 결과를 계산하고 다음 계산을 진행하는 식이지만, sequence는 하나 계산, 하나 계산을 하는 식으로 진행된다.
    * - 따라서 대량 컬렉션이나 필터링, 찾기 연산을 하는 경우 유용하다.
    * - 예를 들어, find 연산으로 이미 하나를 찾았으면 나머지 대량의 데이터는 연산을 취하지 않아도 되므로 sequence가 더 유리하다. */
    val result3: String? = people.asSequence()
        .map { it.name }
        .find { it.startsWith("J")}
    println(result3)


    // nullable
    val nullablePerson: Person? =
        if (System.currentTimeMillis() % 2 == 0L) Person("Even", 22, true)
        else null

    if (nullablePerson != null) {
        println(nullablePerson.age)
    }
    // 컴파일 에러 발생 (nullable이므로)
//    println(nullablePerson.age)

    // null이면 null 반환
    println(nullablePerson?.age)

    // null이면 디폴트(0)
    println(nullablePerson?.age ?: 0)

    // null이면 NPE 발생
//    println(nullablePerson!!.age)

    val notNullPerson: Person = nullablePerson ?: Person(
        "DefaultPerson", 0, false
    )

    println(notNullPerson.age)
}
