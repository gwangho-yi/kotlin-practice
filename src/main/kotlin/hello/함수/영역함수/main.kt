package hello.함수.영역함수

/**
 * ## 영역 함수 ( Scope Functions )
 * - 객체의 컨텍스트 안에서 코드 블록을 실행할 수 있게 해주는 함수들.
 * - let, run, with, apply, also 등이 있다.
 *
 * ## run
 * - 확장 람다를 받는 확장 함수이며, 람다의 결과를 돌려준다.
 * - run 함수는 기본적으로 이렇게 생겼다. 모든 객체에 run을 붙일 수 있다.
 *     - ```kotlin
 *       inline fun <T, R> T.run(block: T.() -> R): R = block()
 *       ```
 * - 람다 내부에서 this로 수신객체 접근
 * - 람다 마지막 표현식이 반환된다.
 */
fun 예제1() {
    var result: Int = "Hello".run {
        println(this) // this = "Hello"
        this.length // 반환
    }

    println(result)

    // 객체 초기화 , 설정

    data class Person (
        var name: String = "",
        var age: Int = 0
    )

    val person: Person = Person().run {
        name = "이광호"
        age = 20
        this // 반환
    }

    // 계산 후 결과 반환
    val message = StringBuilder().run {
        append("Hello, ")
        append("Kotlin")
        toString()
    }

    println(message)

    // null 세이프 같이 사용 가능

    val name: String? = null
    val greeting = name?.run {
        "Hello, $this"
    } ?: "Hello, Stranger"

    println(greeting)

    // 일반 함수 형태로도 사용 가능

    val greeting2 = run {
        "Hello, Kotlin"
    }
}

/**
 * ## with
 * - 매개변수와 확장 람다를 받는 일반 함수. 확장 함수 아니다.
 * - with의 코드를 보면, receiver를 매개변수로 하나 받고, block 확장 람다도 받는다. run 과 동일하게 마지막 표현식을 반환한다.
 *     - `inline fun <T, R> with(receiver: T, block: T.() -> R): R`
 * - run과 다르게 null safe 하지는 않다.
 */
fun 예제2() {
    // 일반 사용법

    val result = with("Hello") {
        println(this) // Hello
        this.length  // 5
    }

    println(result) // 5

    // 객체 프로퍼티 / 메서드 접근

    data class Person(
        val name: String,
        val age: Int,
    )

    val person = Person("광호", 20)

    val result2 = with(person) {
        println(name)
        println(age)
        age + 10
    }

    println(result2)

    val string: String? = "hello"

    // run과 달리 안전 호출 연산자는 사용 불가능하다.
    // [컴파일 오류] with 는 안전 호출이 안 되므로 nullable 수신 객체의 length 에 바로 접근할 수 없다
    // val result3 = with(string) {
    //     length
    // }
    val result3 = with(string) {
        this?.length
    }

    val result4 = string?.run {
        length
    }

    println(result3)
}

/**
 * ## let
 * - run과 비슷하게 생겼다.
 *     `inline fun <T, R> T.let(block: (T) -> R): R`
 * - run과 동일하지만 객체 지시자를 it을 사용한다.
 * - run과 마찬가지로 null safe 연산자 사용 가능하다.
 */
fun 예제3() {
    val result = "hello".let {
        println(it)
        it.length
    }

    val result2 = "hello".let { r ->
        println(r)
        r.length
    }

    val string: String? = null

    val result3 = string?.let {
        it.length
    } ?: "null 임"

    println(result3)
}

/**
 * ## apply
 * - 함수 내부에서 this로 접근
 * - 수신 객체 자체를 반환, Unit을 반환한다.
 * - `inline fun <T> T.apply(block: T.() -> Unit): T`
 * - 주 사용처는 객체 초기화. 그리고 빌터 패턴 구현도 가능하다.
 */
fun 예제4() {
    val result = "hello".apply {
        println(this)
        length // length가 아니라 객체가 반환된다.
    }

    println(result)

    data class Person (
        var name: String = "",
        var age: Int = 0
    )

    val person = Person().apply {
        name = "이광호"
        age = 20
    }

    // 빌더 패턴
    class DatabaseConfig {
        var host: String = "localhost"
        var port: Int = 5432
        var username: String = ""
        var password: String = ""
        var database: String = ""

        fun build(): String {
            return "jdbc:postgresql://$host:$port/$database"
        }
    }

    val config = DatabaseConfig().apply {
        host = "db.example.com"
        port = 5432
        username = "admin"
        password = "secret"
        database = "myapp"
    }.build()
}

/**
 * ## also
 * - 함수 내부에서 it으로 접근
 * - `inline fun <T> T.also(block: (T) -> Unit): T`
 * - apply와 동일하게 수신 객체를 반환
 * - 함수를 열었을 때, it을 생략 불가능하다.
 * - apply와의 차이점
 *     - 주로 it을 명시적으로 사용하기 좋은 로깅 같은 부가 기능 구현할 때 좋을거 같다.
 */
fun 예제5() {
    val result = "hello".also {
        println(it)
        it.length //
    }
    println(result)
}

/**
 * ### 📝 문제 1: 기본 개념 이해
 *
 * 다음 코드들의 출력 결과를 예측해보세요:
 */
fun 예제6() {
    // 문제 1-1

    val result1 = "Kotlin".run {
        println("Length: $length")
        uppercase()
    }
    println(result1) // uppercase() 에 대한 결과가 반환된다. 왜냐하면 run은 마지막 선언된 값을 반환하기 때문이다.

    // 문제 1-2

    val result2 = "Kotlin".let {
        println("Value: $it")
        it.length
    }
    println(result2) // let은 run과 동일한 역할을 한다. 하지만 객체지시자는 it을 사용한다. run과 동일하게 마지막 선언인 it.length를 반환한다.

    // 문제 1-3

    val result3 = "Kotlin".apply {
        println("Processing: $this")
        length // 이 값이 반환될까요?
    }
    println(result3) // apply는 수신 객체를 반환한다. Kotlin이 반환된다.
}

/**
 * ### 📝 문제 2: 실전 활용
 *
 * 다음 요구사항에 맞는 코드를 작성해보세요:
 */
fun 예제7() {
    data class Student(
        var name: String = "",
        var age: Int = 0,
        var grade: String = "",
        var subjects: MutableList<String> = mutableListOf()
    )

    // 문제 2-1: apply를 사용해서 Student 객체를 초기화하세요
    val student = Student().apply {
        name = "이광호"
        age = 12
        grade = "6학년"
        subjects = mutableListOf("KOTLIN", "JAVA")
    }

    // 문제 2-2: with를 사용해서 student 정보를 출력하고 과목 수를 반환하세요
    val subjectCount = with(student) {
        println("Student: $name, $age, $grade")
        subjects.size
    }// 여기에 코드 작성

    // 문제 2-3: let을 사용해서 null safety를 고려한 코드를 작성하세요
    val nullableStudent: Student? = null
    val message = nullableStudent?.let {
        "학생: ${it.name}" // 변환 시 수정: let 안에서는 it 으로 접근 (${name} -> ${it.name})
    } ?: "학생 정보 없음"// 여기에 코드 작성 (학생이 null이면 "학생 정보 없음", 아니면 "학생: ${name}")
}

/**
 * ### 📝 문제 3: 함수 체이닝
 * 다음 코드를 영역 함수를 사용해서 더 간결하게 리팩토링해보세요:
 */
fun 예제8() {
    // 기존 코드

    val numbers = mutableListOf<Int>()
    numbers.add(1)
    numbers.add(2)
    numbers.add(3)
    numbers.add(4)
    numbers.add(5)
    println("Numbers: $numbers")

    val evenNumbers = numbers.filter { it % 2 == 0 }
    println("Even numbers: $evenNumbers")

    val sum = evenNumbers.sum()
    println("Sum: $sum")

    // 리팩토링된 코드 (apply, let, also 등을 활용)

    val numbers2: Int = mutableListOf<Int>().apply {
        add(1)
        add(2)
        add(3)
        add(4)
        add(5)
    }   .also { println("Numbers: $it") }
        .filter { it % 2 == 0 }
        .also { println("Even numbers: $it") }
        .sum()
        .also { println("Sum: $it") }

    // 더 줄이면 이렇게 가능
    // 변환 시 수정: 이름 중복(numbers2) -> numbers3
    val numbers3: Int = mutableListOf(1, 2, 3, 4, 5)
        .also { println("Numbers: $it") }
        .filter { it % 2 == 0 }
        .also { println("Even numbers: $it") }
        .sum()
        .also { println("Sum: $it") }
}

fun main() {
    예제1()
    예제2()
    예제3()
    예제4()
    예제5()
    예제6()
    예제7()
    예제8()
}
