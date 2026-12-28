fun sum2(x: Int, y: Int): Int = x + y

// 람다식: 중괄호로 감싸서 작성
val sumLambda = { x: Int, y: Int -> x + y }

fun main() {
    println(sum2(12, 34))
    println(sumLambda(12, 34))
    println({ x: Int, y: Int -> x + y }(12, 34))
}
