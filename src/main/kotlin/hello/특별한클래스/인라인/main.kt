package hello.특별한클래스.인라인

// 예제1 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄)
@JvmInline
value class Username(val value: String)

@JvmInline
value class Password(val value: String)

/**
 * ## 인라인 클래스
 * - 단일 값을 표현하는 클래스, 컴파일 시점에 해당 값으로 인라인화 된다.
 * - 쉽게 말해 밸류 클래스다
 * - 밸류 클래스이기 때문에 단일 프로퍼티만 허용한다.
 */
fun 예제1() {
    fun login(username: Username, password: Password) {
        println("Login: $username, $password")
    }

    // 런타임에는 다음과 같이 인라인 됨
    fun login(username: String, password: String) {
        println("Login: $username, $password")
    }
}

/**
 * ## 부호 없는 정수
 */
fun 예제2() {
    // 일반 정수 (부호 있음)

    val byte: Byte = 127        // -128 ~ 127
    val short: Short = 32767    // -32,768 ~ 32,767
    val int: Int = 2147483647   // -2,147,483,648 ~ 2,147,483,647
    val long: Long = 9223372036854775807L // -9,223,372,036,854,775,808 ~ 9,223,372,036,854,775,807

    // 부호 없는 정수 (0부터 시작)
    val uByte: UByte = 255u        // 0 ~ 255
    val uShort: UShort = 65535u    // 0 ~ 65,535
    val uInt: UInt = 4294967295u   // 0 ~ 4,294,967,295
    val uLong: ULong = 18446744073709551615u // 0 ~ 18,446,744,073,709,551,615
}

fun main() {
    예제1()
    예제2()
}
