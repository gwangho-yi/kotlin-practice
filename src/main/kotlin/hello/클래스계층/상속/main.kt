package hello.클래스계층.상속

/**
 * ## 하위 선언
 * - 클래스 상속은 주생성자 뒤에 `:상위클래스`
 * 1. 코틀린은 상속에 대해 닫혀 있다.
 *     - **Kotlin의 모든 클래스는 기본적으로 final** → 상속하려면 `open` 키워드 필요
 *     - 상속 시 클래스를 주의 깊게 설계하고 하위 클래스들이 지켜야 하는 내용을 명시적으로 문서화 하는 것을 권장한다.
 *     - 이는 자바에서 상위 클래스 변경 시 동작이 하위에서 제대로 작동하지 않는 이른바, 깨지기 쉬운 기반 클래스 문제를 야기하기 때문에 생긴 철학이다.
 * 2. 오버라이드 시에는 반드시 `override` 명시
 *     - 코틀린에서는 멤버 역시도 기본 final이다.
 *     - 동일 한 이름의 멤버를 구현한다면 반드시 상위에서 open으로 열어주고, 하위에서는 override 해준다.
 *     - 자바에서는 override가 강제되지 않지만, 실수로 하위에서 상위의 동작을 수정하는 경우 발생, 깨지기 쉬운 기반 클래스 문제 야기
 */
fun 예제1() {
    // Kotlin의 모든 클래스는 기본적으로 final
    // 상속하려면 open 키워드 필요

    open class Vehicle() {
        open fun drive(): Unit {} // open 에러 없으면 컴파일 에러

        open fun finalDrive(): Unit {}
    }

    class Car(): Vehicle() {
        override fun drive(): Unit{} // override 없으면 컴파일 에러

        final override fun finalDrive() {} // final 선언 시 더 이상 상속 불가능
    }

    // open 없으면 컴파일 에러
    // class Vehicle() {} // final 클래스
    // class Car(): Vehicle() {} // 에러: This type is final, so it cannot be inherited from
}

/**
 * ### 멤버와 확장
 * - 클래스 멤버는 런타임에 인스턴스의 타입에 따라 호출이 결정된다.
 * - 확장은 항상 정적으로 호출 대상이 결정된다.
 */
fun 예제2() {
    open class Vehicle() {
        open fun start() {
            println("움직입니다")
        }
    }

    fun Vehicle.stop() {
        println("움직임을 멈춥니다")
    }

    class Car : Vehicle() {
        override fun start() {
            println("달립니다")
        }
    }

    fun Car.stop() {
        println("달리기를 멈춥니다")
    }

    val vehicle: Vehicle = Car()
    println(vehicle.start()) // Car의 start 호출
    println(vehicle.stop())  // Vahicle의 stop 호출
}

/**
 * ### data 클래스
 * - 항상 final이며 open 선언 불가능
 * - 일반 클래스 상속 가능
 * - 같은 data class 끼리는 상속이 불가능하다. 이유는 아래 메서드들 때문이다.
 * - 컴파일러가 자동으로 생성하는 메서드들:
 *     - equals()
 *     - hashCode()
 *     - toString()
 *     - copy()
 *     - componentN() (구조 분해용)
 */
fun 예제3() {
    // 만약 이것이 가능하다면...
}

fun main() {
    예제1()
    예제2()
    예제3()
}
