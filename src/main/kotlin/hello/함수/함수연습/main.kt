package hello.함수.함수연습

/**
 * 문제 1: 올바른 영역 함수 고르기
 */
fun 예제1() {
    data class User(
        var name: String = "",
        var email: String = "",
        var age: Int = 0
    )

    // 1-1. User를 생성하고 초기화한 뒤, User 객체 자체를 반환하고 싶다.
    val user = User().run {
        name = "이광호"
        email = "test"
        age = 20
        this
    }

    println(user)

    // 1-2. user가 null일 수도 있는데, null이 아닐 때만 "이름: xxx" 문자열을 만들고 싶다.

    val nullable: User? = null
    val greeting:String = nullable?.run {
        "이름: ${this.name}"
    } ?: "사용자 없음"

    val greeting2:String = nullable?.let {
        "이름: ${it.name}"
    } ?: "사용자 없음"

    println(greeting)
    println(greeting2)

    // 1-3. user의 여러 프로퍼티를 출력하되, 반환값은 필요 없다.
    //       매번 user. 을 쓰기 귀찮다.
    with(user) {
        println(name)
        println(email)
        println(age)
    }

    // 1-4. 리스트를 만들고 초기화한 뒤, 로그를 남기고, 원본 리스트를 그대로 다음 체인에 넘기고 싶다.

    val numbers = mutableListOf(1, 2, 3)
        .also { println("생성된 리스트: $it") }
        .filter { it > 1 }
}

/**
 * 문제 2: 함수 타입 변환
 */
fun 예제2() {
    // 2-1. 아래 함수를 람다로 변환하세요

    fun isEven(n: Int): Boolean = n % 2 == 0
    val isEvenLambda: (n: Int) -> Boolean = { it % 2 == 0 }

    println(isEvenLambda(2))

    // 2-2. 아래 함수를 수신 객체가 있는 람다(확장 람다)로 변환하세요

    fun addExclamation(s: String): String = "$s!"

    val addExclamation: String.() -> String = { "$this!" }

    // 사용: "Hello".addExclamation() 이 "Hello!" 가 되어야 함

    // 2-3. 아래 두 함수를 합성(compose)하는 고차 함수를 작성하세요
    //      compose(f, g)(x) 는 f(g(x)) 와 같아야 합니다.
    val double = { x: Int -> x * 2 }
    val addOne = { x: Int -> x + 1 }

    fun <A, B, C> compose(
        f: (B) -> C,
        g: (A) -> B
    ): (A) -> C = { f(g(it)) }

    val doubleThenAddOne = compose(addOne, double)
    println(doubleThenAddOne(3))
}

fun main() {
    예제1()
    예제2()
}
