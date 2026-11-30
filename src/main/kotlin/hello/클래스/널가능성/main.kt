package hello.클래스.널가능성

/**
 *
 * ### 널 가능성
 * - 자바 : 자바는 모든 참조 타입 변수에 null 값을 대입 가능. -> 하지만 런타임 실행 시 NPE 발생.
 * - 코틀린 :  널 값이 될 수 있는 참조 타입과 null 값이 될 수 없는 참조 타입을 확실히 구분해야 함.
 *
 * nullable : ?
 * - 코틀린에서는 optional 사용하지 않는다
 * - String? 처럼 Type? 으로 nullable 표시한다.
 * - Int?, Boolean? 원시 타입은 int, boolean이 아니라 Int, Boolean 레퍼 타입이 된다.
 *
 * non-null assertion : !!
 * - null 아님 단언이라고 부른다.
 * - KotlinNullPointerException 발생 시킬 수 있다.
 * */
fun 예제0() {

    println(isLetterString("abc")) // 실행 가능
    // println(isLetterString(null)) // 컴파일 오류 null 대입 불가

    val n: Int = 1 // int 원시 타입
    val x: Int? = 1 // Integer int 박싱한 타입

    throw KotlinNullPointerException()

}

fun isLetterString(s: String) :  Boolean {
    if (s.isEmpty()) return false
    for (ch in s)
        if (!ch.isLetter()) return false
    return true
}

fun isLetterString2(s: String?): Boolean {
    if (s == null) return false

    if (s.isEmpty()) return false

    for (ch in s) if (!ch.isLetter()) return false

    return true
}

fun describeNumber(n: Int?) = when(n) {
    null -> "null"
    in 0..10 -> "small"
    in 11..100 -> "large"
    else -> "out of range"
}

/**
 * ## 널 가능성
 * - 자바 : 자바는 모든 참조 타입 변수에 null 값을 대입 가능. -> 하지만 런타임 실행 시 NPE 발생.
 * - 코틀린 :  널 값이 될 수 있는 참조 타입과 null 값이 될 수 없는 참조 타입을 확실히 구분해야 함.
 *
 * ### Nullable Type Operator (널 허용 타입 연산자) : ?
 * - 코틀린에서는 optional 사용하지 않는다
 * - String? 처럼 Type? 으로 nullable 표시한다.
 * - Int?, Boolean? 원시 타입은 int, boolean이 아니라 Int, Boolean 레퍼 타입이 된다.
 */
fun 예제1() {
    fun main() {

        println(isLetterString("abc")) // 실행 가능
    //     println(isLetterString(null)) // 컴파일 오류 null 대입 불가

        val n: Int = 1 // int 원시 타입
        val x: Int? = 1 // Integer int 박싱한 타입

        throw KotlinNullPointerException()

    }

    fun isLetterString(s: String) :  Boolean {
        if (s.isEmpty()) return false
        for (ch in s)
            if (!ch.isLetter()) return false
        return true
    }

    fun isLetterString2(s: String?): Boolean {
        if (s == null) return false

        if (s.isEmpty()) return false

        for (ch in s) if (!ch.isLetter()) return false

        return true
    }
}

/**
 * ### Non-Null Assertion(null 아님 단언 연산자) : !!
 * - null 아님 단언 연산자.
 * - 원래 타입의 null 이 될 수 없다는 표시
 * - nullable 타입을 non-null 타입으로 강제 변환하는 연산자
 * - null이 될 시 KotlinNullPointerException 발생 시킨다.
 * - 자바의 기본 선언과 비슷하지만 명시적 표현이라는게 차이점
 * - 사용해도 되는 경우
 *     - 100% null 값이 안 들어오리라는 확신이 있을 때
 *     - ? 연산자로 선언 후 값이 바로 초기화 된 경우
 * - 함부러 사용하면 NPE 발생할 가능성이 있기 때문에 가급적 사용하지 않는다.
 */
fun 예제2() {
    var name: String? = null // nullable

    fun initialize() {
        name = "John" // 값 초기화
    }

    fun sayHello() {
        println(name!!.uppercase()) // non-null
    }

    initialize()
    println(sayHello())
}

/**
 * ### Safe Call Operator (안전 호출 연산자) : ?.
 * - 수신 객체(왼쪽 피연산자) 가 null이 아닌 경우 일반 함수처럼 동작한다.
 * - 수신 객체가 null일 경우 null 반환한다.
 * - '값이 없을 수도 있는 값'을 안전하게 처리한다는 점에서는 자바 Optional과 목적이 같다.
 *     - 하지만 자바의 Optional은 객체를 생성해야한다. 자원 더 먹는다
 *     - 자바는 Optional.ofNullable 로 명시적으로 래핑하지 않으면 nullable 한지 알 수 없다.
 *     - 옵셔널 체이닝은 ?.보다 문법적으로 더 길다
 */
fun 예제3() {
    fun readInt1(): Int? {
        val tmp = readLine()
        return if (tmp != null) tmp.toInt()
               else null
    }

    fun readInt2() = readLine()?.toInt() // 위 코드와 동일한 코드다

    println(readInt2())
}

fun 예제4() {
    //val name: String? = null
    // val length = name.length  // 컴파일 에러! nullable에 직접 접근 불가

    val name: String? = null
    val length = name?.length   // null 반환, 예외 발생하지 않음
}

/**
 * ## 널 복합 연산자(엘비스 연산자) : ?:
 * - null을 대신할 디폴트 값을 지정할 수 있다.
 * - 수신객체가 null이면 오른쪽 값을 적용한다.
 */
fun 예제5() {
    fun sayHello(name: String?) {
        println("Hello, ${name ?: "there"}!")
    }

    println(sayHello(null))
}

fun main() {
    runCatching { 예제0() }.onFailure { println("예외: $it") } // 일부러 예외가 나는 예제
    예제1()
    예제2()
    예제3()
    예제4()
    예제5()
}
