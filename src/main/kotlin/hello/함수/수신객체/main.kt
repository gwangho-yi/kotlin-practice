package hello.함수.수신객체

fun 예제1() {
    fun example(
        operation: String.(String) -> Unit // 수신 객체의 타입을 지정한다.
    ) : Unit {
        "Hello".operation("World") // 수신 객체 : Hello, 파라메터 : World
        operation("Hello", "World") // 일반 함수처럼 호출 가능
    }

    example {
        println(this + it)
    }

    fun double(
        value: Int,
        operation: Int.(Int) -> Int
    ) : Int = value.operation(value)

    val rerult = double(2) { this * it }

    println(rerult)
}

/**
 * ## 수신 객체가 있는 호출 가능 참조
 * - 확장 함수나 멤버 함수를 `::` 연산자로 참조할 때 사용
 * - **"확장 함수 / 멤버 함수 참조"** 라고 생각하자. 책에는 표현이 좀 어렵게 되어있네
 */
fun 예제2() {
    fun aggregate(
        numbers: IntArray,
        operation: Int.(Int) -> Int
    ): Int {
        var result = 0
        for (number in numbers) result = result.operation(number)
        return result
    }

    val numbers = intArrayOf(1, 2, 3, 4, 5)
    println(aggregate(numbers, Int::max))
}

/**
 * 수신 객체 지정 람다가 이름 없는 확장 함수라고도 불리는 이유
 *
 */
fun 예제3() {
    // 1. 확장 함수: 이름이 있음
    fun String.shout(): String = this.uppercase() + "!"

    // 2. 수신 객체 지정 람다: 이름 없이 값으로 다룸
    val shout: String.() -> String = { this.uppercase() + "!" }   // this 생략 가능

    "안녕하신가".shout()
    // shout("하이")


}


fun main() {
    예제1()
    예제2()
}

private fun Int.max(number: Int) = if ( this > number ) this else number
