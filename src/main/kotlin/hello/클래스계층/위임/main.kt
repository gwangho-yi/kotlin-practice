package hello.클래스계층.위임

/**
 * ### 위임
 * - Java 같은 객체 지향 언어는 상속보다는 합성을 강조한다. 단일 상속만 허용하고, 합성은 인터페이스로 해결하는 방식으로 사용해 왔다.
 * - 인터페이스에 구현해야 할 기능들이 많다면 모두 override 받아서 구현해야한다.
 * - 위임을 사용하면 **인터페이스의 기능 중 내가 필요한 기능만 커스텀하고 원래 존재하던 다른 기능은 기존의 구현체를 사용한다.**
 * - 실제 코드 동작 방식은 컴파일 타임에 모든 메서드를 자동으로 생성해준다.
 */
fun 예제1() {
    class MyList: MutableList<String> by ArrayList() {

        // removeAt 만 구현하고 나머지 MutableList의 기능들은 원래 구현체를 사용한다
        override fun removeAt(index: Int): String {
            return "element $index"
        }

    }

    // ArrayList의 모든 기능을 위임받되, 일부만 오버라이드
    class LoggingList<T>(
        private val innerList: MutableList<T> = mutableListOf()
    ) : MutableList<T> by innerList {

        // 특정 메서드만 로깅 기능 추가
        override fun add(element: T): Boolean {
            println("요소 추가: $element")
            return innerList.add(element)
        }

        override fun remove(element: T): Boolean {
            println("요소 제거: $element")
            return innerList.remove(element)
        }

        // 나머지 수십 개의 List 메서드들은 모두 innerList에 위임
        // 실제 구현 될 때는 MutableList의 모든 기능들이 LoggingList에 추가된다.
    }
}

fun main() {
    예제1()
}
