package hello.특별한클래스.데이터

/**
 * ## 데이터 클래스
 * - 데이터를 담는 목적으로 만들어진 클래스
 * - `abstract`, `open`, `inne`, `sealed`가 될 수 없다.
 */
fun 예제1() {
    data class Person (
        val firstName: String,
        val familyName: String,
        val age: Int
    )

    /**
    * toString()
    * */
    val person = Person("John", "Doe", 25)
    println(person) // 자동으로 toString 생성

    /**
     * equals() hashcode()
     * */

    val person2 = Person("광호", "이", 35)
    println(person == person2)

    /**
     * copy() - 일부 값만 변경하는게 가능하다.
     * */

    val person3 = person.copy(age = 31)

    /**
    * component() 구조 분해 선언
    * */
    val (firstName, familyName, age) = person3
}

fun main() {
    예제1()
}
