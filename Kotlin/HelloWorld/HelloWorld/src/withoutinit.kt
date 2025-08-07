class User2(name2: String, age2: Int) {
    val displayName2: String = "User: $name2"
    val isAdult2: Boolean = age2 >= 18

    // No init block here

    fun printInfo() {
        println("$displayName2, Adult: $isAdult2")
    }
}

fun main() {
    val user = User2("Alice", 20)
    user.printInfo()
}
