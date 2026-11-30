package hello.제네릭

/**
 * # 제네릭
 * - 타입을 파라메터화하는 기능
 * - 클래스나 함수에 타입을 파라메터로 넘길 수 있다.
 * - 흔히 보는 T 는 타입 파라메터를 나타낸다. 꼭, T일 필요는 없다. S, R 등 설정 가능
 * - Java 5부터 도입
 */
fun 예제1() {
    class Box<T>(val t: T)

    val box = Box<Int>(10)
}

/**
 * 제네릭은 왜 필요한걸까? 제네릭이 나오기 전에는 무엇을 했길래?
 * @link https://github.com/gwangho-yi/posting/tree/master/programings/%EC%9E%90%EB%B0%94/%EC%A0%9C%EB%84%A4%EB%A6%AD(Generic)
 */
fun 예제2() {
    class OldBox(val t: Any) // Any를 Object라고 할 때

    val box = OldBox(10)
    box.t as Int // 정상 응답
    box.t as String // 에러 발생 X

    // Java 1.4 이하 - 지옥의 캐스팅
    // [자바 코드] 코틀린으로는 컴파일되지 않는 자바 예시
    // List list = new ArrayList();  // 타입 지정 불가
    // list.add("Hello");
    // list.add("World");
    // list.add(123);  // 아무거나 다 들어감!

    // // 꺼낼 때마다 캐스팅 필수
    // String str = (String) list.get(0);  // OK
    // String str2 = (String) list.get(2);  // 런타임 에러! (Integer를 String으로)
}

/**
 * 보다시피
 */

fun main() {
    예제1()
    runCatching { 예제2() }.onFailure { println("예외: $it") } // 일부러 예외가 나는 예제
}
