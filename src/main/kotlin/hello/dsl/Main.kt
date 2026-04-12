package hello.dsl

data class User(
    var name: String = "",
    var age: Int = 0,
    var email: String = "",
    var address: String = "",
)

fun user(block: User.() -> Unit): User {
    return User().apply(block)
}

class Main {
}