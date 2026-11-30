package hello.특별한클래스.이넘

import kotlin.enums.enumEntries

// 예제1 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄)
enum class Direction {
    NORTH, SOUTH, WEST, EAST;

    fun rotate(
        direction: Direction
    ) = when (direction) {
        NORTH -> SOUTH
        SOUTH -> WEST
        WEST -> NORTH
        EAST -> SOUTH
    }
}

enum class Calculate {
    PLUS {
        override fun invoke(a: Int, b: Int): Int = a + b
    },
    MINUS {
        override fun invoke(a: Int, b: Int): Int = a - b
    };

    abstract fun invoke(a: Int, b: Int): Int
}

/**
 * 확장 함수
 * */
enum class Color(val r: Int, val g: Int, val b: Int) {
    RED(255, 0, 0),
    GREEN(0, 255, 0),
    BLUE(0, 0, 255);
}

fun 예제1() {
    /**
     * when 모은 상수 사용 시 else 생략 가능
     * */

    Direction.EAST.rotate(Direction.NORTH)

    /**
    * 메서드 구현
    * */

    fun Color.isWarm(): Boolean = when (this) {
        Color.RED, Color.GREEN -> true
        Color.BLUE -> false
    }
}

// 예제2 에서 사용 (함수 안에 선언할 수 없어서 밖으로 꺼냄)
enum class Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

fun 예제2() {
    /**
     * enumValues<Day>()
     * */

    val alldays: Array<Day> = enumValues<Day>()
    println(alldays.contentToString())

    /**
     * enumValueOf<T>()
     * */

    val monday = enumValueOf<Day>("MONDAY")
    println(monday)

    /**
     * enumEntries<Day>()
     * enumValues<T>()는 매번 새로운 배열을 생성
     * enumEntries<T>()는 캐시된 불변 리스트 반환 (더 효율적)
     * List 메서드 사용 (더 다양한 컬렉션 기능)
     * */

    val days: List<Day> = enumEntries<Day>()
    println(days)

    val somdays = enumEntries<Day>().filter { it.ordinal >= 2 }
    println(somdays)

    /**
     * entries
     * 컴파일 시점에 List로 만들어 준다.
     * */
    Day.entries.size
    Day.entries.get(1)
    Day.entries.forEach {  }
}

fun main() {
    예제1()
    예제2()
}
