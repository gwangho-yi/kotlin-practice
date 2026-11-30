package hello.함수.확장

/**
 * ## 확장함수
 * - 어떤 클래스의 멤버인 것처럼 호출 할 수 있는 함수
 * - 자바에서 매번 만들던 유틸리티 클래스를 이제 안 써도 된다.
 * - 타입에 체이닝해서 함수를 사용하는 것도 가능하다.
 * - 만들어진 확장 함수는 ide에서 자동완성 지원해준다.
 */
fun 예제1() {
    fun String.inValidEmail(): Boolean {
        return this.contains("@") && this.contains(".") // this 는 수신자 객체
    }

    val email = "dlrhkdgh21@gmail.com"
    println(email.inValidEmail())
}

// 예제2 에서 사용 (확장 프로퍼티는 함수 안에 선언할 수 없어서 밖으로 꺼냄)
val String.새로운프로퍼티: String
    get() = this + " 새로운 프로퍼티입니다"

var String.새로운프로퍼티2: String
    get() = "새로운 프로퍼티2"
    set(value) {
        println(value)
    }

/**
 * ## 확장 프로퍼티
 * - 기존 클래스에 새로운 프로퍼티를 추가할 수 있게 해주는 기능
 */
fun 예제2() {
    println("안녕".새로운프로퍼티)
}

/**
 * ## 클래스 멤버인 확장 함수
 * - 클래스 내부에서 정의되는 확장 함수나 확장 프로퍼티.
 * - 일반적으로 사용하는 `String.함수` 같은 확장 함수와 달리 클래스 멤버로 정의되고 두 개의 수신 객체를 가진다.
 *     - 확장 수신자     ex) String
 *     - 디스패치 수신자  ex) 멤버 확장 함수를 감싸고 있는 외부 클래스
 */
fun 예제3() {
    class OuterClass {
        // 멤버 확장 함수
        fun String.extensionFunction(): Unit {

            this              // String 인스턴스 (확장 수신자)

            this@OuterClass  // Outer 인스턴스 (디스패치 수신자)

        }

        fun String.addSuffix(): String {
            return this + " (완료)"
        }

    }

    val outer = OuterClass()
    outer.run {
        "".extensionFunction()
        "".addSuffix()
    }

    class MessageProcessor {
        private val prefix = "처리 됨"
        private val timestamp = System.currentTimeMillis()

        private fun String.processMessge(): String {
            val message = this.trim().uppercase() // 확장 수신자

            val prefixMessage = this@MessageProcessor.prefix + message
            val timeInfo = "(시간: ${this@MessageProcessor.timestamp})"

            return prefixMessage + timeInfo
        }

        fun handleMessage(input: String): String {
            return input.processMessge()
        }
    }

    val process = MessageProcessor()
    val result =  process.handleMessage("  hello world!  ")
    println(result)
}

fun main() {
    예제1()
    예제2()
    예제3()
}
