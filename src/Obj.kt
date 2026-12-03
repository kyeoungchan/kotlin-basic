object NumberUtils {
    // object 클래스 내부의 메서드는 모두 static 메서드
    fun sum(a: Int, b: Int): Int {
        return a + b
    }

    fun multiply(a: Int, b: Int): Int {
        return a * b
    }
}

// data class는 롬복의 @Data와 같다. toString,equals, hashcode 등 구현
data class Child2(val subName: String, val familyName: String, val age: Int) {

    companion object {
        const val MAX_CHILDREN_COUNT = 4
        fun ofDefaultAge(
            subName: String,
            familyName: String,
        ): Child2 = Child2(subName, familyName, 0)
    }
}

fun main() {
    println(NumberUtils.sum(1, 2))
    println(Child2.ofDefaultAge("Snow", "John").age)
    println(Child2.ofDefaultAge("Snow", "John"))
}