package hello.클래스.객체

// 예제1 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄)
object Application {

    val name = "My Application"

    override fun toString() = name

    fun exit() {}

}

/**
 * ## 객체
 * - 객체선언 object
 * - 동반객체 companion object
 *
 * ### 객체 선언
 * - 싱글턴 패턴 : 어떤 클래스가 인스턴스가 오직 하나만 존재하게 보장하는 것.
 * - 코틀린에서는 class 선언 대신에 object 객체선언 만으로 싱글턴 패턴 정의가 가능하다.
 */
fun 예제1() {
    fun describe(app: Application) = app.name // 여기서 Application 은 타입

    println(Application) // "My Application"  -> 여기서 Application은 값,  toString 호출

    println(describe(Application)) // "My Application"
}

// 예제2 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄, 예제1 의 Application 과 이름이 겹쳐서 Application2 로 변경)
class Application2 private constructor(val name: String) {
    object Factory {
        fun create(name: String): Application2 {
            val name = name
            return Application2(name)
        }
    }
}

/**
 * ### 동반 객체
 * - 내부 객체를 사용하면 생성자를 사용하지 못하게 강제하고 하나의 생성 메서드만 실행하게 할 수 있다.
 * - private constructor 로 막지 않으면 외부에서는 Application 자체로 생성이 가능하기 때문에 동반 객체의 메서드에만 접근 가능하게 만들 수 있다.
 */
fun 예제2() {
    val app = Application2.Factory.create("My Application")
    println(app)

    // Application2("sdfd") // 직접생성은 허용되지 않는다.
}

// 예제3 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄, 다른 예제와 이름이 겹쳐서 Application3 로 변경)
class Application3 private constructor(val name: String) {
    companion object {
        fun create(name: String): Application3 {
            val name = name
            return Application3(name)
        }
    }
}

/**
 * - `Application.Factory.create` 는 사용하기 길다 -> companion 키워드를 붙이면 동반 객체로 생성 가능
 * - 동반 객체는 하나의 클래스에서 둘 이상 생성 불가능하다.
 */
fun 예제3() {
    val app = Application3.create("My Application")
    println(app)
}

fun main() {
    예제1()
    예제2()
    예제3()
}
