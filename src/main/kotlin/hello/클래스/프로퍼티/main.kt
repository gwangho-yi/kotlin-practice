package hello.클래스.프로퍼티

/**
 * ## 단순한 변수 이상인 프로퍼티
 *
 * ### 최상위 프로퍼티
 * - 클래스나 함수 외부, 파일의 최상위 레벨에 선언되는 프로퍼티
 * - 전역 변수나 상수와 비슷한 역할을 한다.
 */
fun 예제1() {
    val APP_NAME = "MyApp"
    var debugMode = false
    val MAX_RETRY_COUNT = 3

    class MyClass {
        // 이건 클래스 프로퍼티 (최상위 아님)
        val name = "test"
    }
}

/**
 * ### 늦은 초기화
 * - 프로퍼티 선언 시점이 아닌, 나중에 값을 초기화 하는 것.
 * - `lateinit` : 변경 가능한 프로퍼티용
 *     - var + non-null 타입만 가능하다
 *     - 원시 타입, val, nullable 불가
 *     - 값을 미리 초기화 할 수 없는 상황에서 사용한다. ex) 의존성 주입
 *
 *
 * - `lazy` : 읽기 전용 프로퍼티용
 *     - 프로그램 시작 시점이 아닌, 코드 실행 시점에 로딩 가능하다.
 */
fun 예제2() {
    lateinit var lateName: String

    fun initName() {
        lateName = "yigwangho"
    }

    //initName()
    println(lateName) // UninitializedPropertyAccessException 발생

    // Repository 는 지역 클래스라서 사용하는 곳보다 먼저 선언해야 한다 (변환 시 위치 이동)
    class Repository {
        fun init() {
            println("repository init")
        }
    }

    class Service {
        private var repository: Repository? = null  // nullable로 선언해야 함

        fun setRepository(repo: Repository) {
            repository = repo
        }

        fun getRepository(): Repository {

            // 항상 null 체크를 해줘야한다.
            return repository?: throw IllegalStateException("Repository not initialized")
        }
    }

    class Service2 {
        private lateinit var repository: Repository // nullable 없이 사용 가능하다.

        fun setRepository(repo: Repository) {
            repository = repo
        }

        fun getRepository(): Repository {
            return repository
        }
    }

}

fun 예제3() {
    val name: String = "gwangho" // 프로그램 시작 시 로딩

    val lazyName: String by lazy { // 실제 호출 되는 시점에 로딩
        "gwangho"
    }
}

/**
 * ### 커스텀 접근자
 * - 프로퍼티 값을 읽거나 쓸 때 호출되는 함수
 * - 쉽게 말해서 getter / setter
 * - 아래 fullName은 메모리를 차지하지 않는다. 프로퍼티 형태인 함수이기 때문에 프로퍼티를 읽을 때 계산 된다.
 */
fun 예제4() {
    class Person(val firstName: String, val familyName: String) {
        val fullName: String
            get() = "$firstName $familyName"

        var age: Int? = null
            set(value) {
                if (value != null && value <= 0) {
                    throw IllegalArgumentException("Age cannot be less than zero")
                }
                field = value
            }
    }

    val person = Person("gwangho", "yi")
    person.age = 20
    println(person.age)
    println(person.fullName)
}

fun main() {
    예제1()
    runCatching { 예제2() }.onFailure { println("예외: $it") } // 일부러 예외가 나는 예제
    예제3()
    예제4()
}
