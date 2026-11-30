package hello.클래스계층.추상클래스와인터페이스

/**
 * ## 추상 클래스와 추상 멤버
 * - 기본 클래스는 final 이지만 추상 클래스는 open이 기본이다.
 * - 추상 멤버와 일반 멤버 선언 가능하다.
 */
fun 예제1() {
    abstract class Character {

        abstract val name: String

        abstract fun attack(target: Character)

        open val maxHealth: Int = 100 // 오버라이드 하려면 open 필요

        final fun call() { // 일반 메서드 (final이므로 자식에서 오버라이드 불가)
            println(name)
        }
    }

    class Human(
        override var name: String,
        override val maxHealth: Int
    ): Character() {
        override fun attack(target: Character) {
            TODO("Not yet implemented")
        }
    }
}

// 예제2 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄)
interface MyInterface {
    val property: String

    fun defaultMethod() {
        println(property)
    }
}

// 함수형 인터페이스
fun interface funciInterface {
    fun invoke(x: Int): String
}

/**
 * ## 인터페이스
 * - 자바는 불가능 했지만 프로퍼티를 선언 가능하다.
 * - 메서드 자체도 default 선언 없이 바로 선언 가능.
 * - 함수형 인터페이스 선언 시  `fun interface` 로 선언 가능
 */
fun 예제2() {
}

// 예제3 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄)
interface Vehicle {
    val currentSpeed: Int
}

interface Car : Vehicle {
    override val currentSpeed: Int

}

interface Truck : Vehicle {
    override val currentSpeed: Int

}

/**
 * ### 다이아몬드 상속
 * - 인터페이스에서는 생성자, 상태를 사용할 수 없다.
 * - 다중 상속 문제 때문에 그런데 정확히 표현하자면 상태를 표현하는 것은 가능하지만, 값을 할당하는 행위는 불가능하다
 * - 값을 할당하는 것은 구현체의 몫이다. 메모리에 동일한 변수가 저장되어 있다면 상속받은 입장에서는 어떤 메모리를 바라봐야하는걸까?
 * - 이런 메모리 접근 패턴 예측이 힘들어지기 때문에 애초에 자바에서부터 인터페이스는 생성자와 상태를 가질 수 없다.
 */
fun 예제3() {
    // 다이아몬드 상속 문제

    class Apphibia : Car, Truck {
        override val currentSpeed: Int
            get() = 0
    }
}

// 예제4 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄)
fun interface StringProcessor {
    fun process(x: String)
}

/**
 * ### 함수형 인터페이스
 * - 추상 메서드를 하나만 가지는 메서드
 * - 람다식으로 간단히 구현 가능
 */
fun 예제4() {
    val processor = StringProcessor { x -> x.uppercase() }

    val processor2 = StringProcessor { it.uppercase() }
}

// 예제5 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄)
sealed class Result {

    class Success(val value: Any) : Result() {
        fun showResult() = println("Success: $value")
    }
    class Error(val message: String) : Result() {
        fun exception() { throw Exception(message) }
    }

}

/**
 * ## 봉인 클래스
 * - 제한된 상속 계층을 만들 때 사용한다.
 * - when 사용 시, enum과 비슷하게 else 표현 없이 모든 경우를 커버할 수 있다.
 * - when 표현식과 궁합이 좋다.
 */
fun 예제5() {
    fun runComputation(a: Int, b: Int): Result {
        if (a+b == 10) return Result.Success(a+b)
        return Result.Error("a+b is not 10")
    }

    val message = when(val result = runComputation(10, 10)) {
        is Result.Success -> result.showResult()
        is Result.Error -> result.exception()
    }
}

fun main() {
    예제1()
    예제2()
    예제3()
    예제4()
    runCatching { 예제5() }.onFailure { println("예외: $it") } // 일부러 예외가 나는 예제
}
