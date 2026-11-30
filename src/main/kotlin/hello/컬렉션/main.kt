package hello.컬렉션

/**
 * ## 컬렉션 계층 구조
 * - 컬렉션은 불변, 가변 두 가지로 나뉜다.
 */
fun 예제1() {
    /**
    * List
    * */

    // 불변 컬렉션 (읽기 전용)

    val readOnlyList: List<String> = listOf("a", "b", "c")
    val readOnlySet: Set<String> = setOf("a", "b", "c")
    val readOnlyMap: Map<String, Int> = mapOf("a" to 1, "b" to 2)

    // 가변 컬렉션 (읽기/쓰기 가능)
    val mutableList: MutableList<String> = mutableListOf("a", "b", "c")
    val mutableSet: MutableSet<String> = mutableSetOf("a", "b", "c")
    val mutableMap: MutableMap<String, Int> = mutableMapOf("a" to 1, "b" to 2)

    /**
     * Set
     * */
    // 불변
    val colors: Set<String> = setOf("red", "green", "blue", "red") // 중복 제거됨
    println(colors.size)        // 3
    println(colors.contains("red")) // true
    // 가변

    val mutableColors: MutableSet<String> = mutableSetOf("red", "green")
    mutableColors.add("blue")      // [red, green, blue]
    mutableColors.add("red")       // [red, green, blue] (중복 무시)
    mutableColors.remove("green")  // [red, blue]

    /**
     * Map
     * */
    // 불변

    val userAges: Map<String, Int> = mapOf(
        "Alice" to 25,
        "Bob" to 30,
        "Charlie" to 35
    )

    println(userAges["Alice"])     // 25
    println(userAges.get("Alice")) // 25
    println(userAges.getValue("Alice")) // 25 (키가 없으면 예외)
    println(userAges.keys)         // [Alice, Bob, Charlie]
    println(userAges.values)       // [25, 30, 35]
    println(userAges.entries)      // 키-값 쌍들

    // 가변

    val mutableUserAges: MutableMap<String, Int> = mutableMapOf("Alice" to 25, "Bob" to 30)
    mutableUserAges["Charlie"] = 35        // 추가
    mutableUserAges.put("David", 40)       // 추가
    mutableUserAges["Alice"] = 26          // 수정
    mutableUserAges.remove("Bob")          // 제거

    // 특정 구현체 사용

    val hashMap = hashMapOf("a" to 1, "b" to 2)     // HashMap
    val linkedMap = linkedMapOf("a" to 1, "b" to 2) // LinkedHashMap
    val sortedMap = sortedMapOf("b" to 2, "a" to 1) // TreeMap
}

fun main() {
    예제1()
}
