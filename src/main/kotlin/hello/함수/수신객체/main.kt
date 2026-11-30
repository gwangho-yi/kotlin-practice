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

    // fun Int.max 는 파일 맨 아래로 옮김 (object 안의 확장 함수는 Int::max 로 참조할 수 없음)

    val numbers = intArrayOf(1, 2, 3, 4, 5)
    println(aggregate(numbers, Int::max))
}

fun main() {
    예제1()
    예제2()
}

private fun Int.max(number: Int) = if ( this > number ) this else number
