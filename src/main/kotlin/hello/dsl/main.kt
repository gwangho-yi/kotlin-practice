package hello.dsl

data class User(
    var name: String = "",
    var age: Int = 0,
    var email: String = "",
    var address: String = "",
)

fun user(block: User.() -> Unit): User {
    return User().apply(block)
}

class Main {
}

/**
 * ## DSL
 * - 도메인 특화 언어
 * -
 * - 학습 단계
 *     - 람다와 수신 객체
 *     -
 */
fun 예제1() {
    fun lambda(action: (StringBuilder) -> Unit): String {
        val sb = StringBuilder()
        action(sb)
        return sb.toString()
    }

    val a = lambda { sb ->
        sb.append("Hello ")
        sb.append("Kotlin")
    }

    println(a)
}

fun 예제2() {
    fun exLambda(action: StringBuilder.() -> Unit): String {
        val sb = StringBuilder()
        sb.action()
        return sb.toString()
    }
    val b = exLambda {
        this.append("Hello ")
        append("Kotlin")
    }

    println(b)
}

fun main() {
    예제1()
    예제2()
}
