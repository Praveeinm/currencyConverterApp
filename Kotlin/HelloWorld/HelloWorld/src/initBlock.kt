//INTIT BLOCK

/*
init is an initializer block.

It contains code that runs when an instance of the class is created.

It allows you to execute logic that depends on the constructor parameters or property initializers.

You can have multiple init blocks — they run in the order they appear, interleaved with property initializers.
*/

//---------------------------------------------------------------------------------------------------------------

//WHY INIT

/*
The primary constructor itself cannot have any code — it only declares parameters.

So, if you want to run code during object creation, such as validation, logging, or any other setup, you put that code inside init.

It helps you keep initialization logic organized inside the class
*/

class User(name: String, age: Int) {
    val displayName: String
    val isAdult: Boolean

    init {
        println("Initializing User object...")  // Code runs when object is created

        // You can do complex logic here
        if (age < 0) {
            throw IllegalArgumentException("Age cannot be negative")
        }

        displayName = "User: $name"
        isAdult = age >= 18
    }

    fun printInfo() {
        println("$displayName, Adult: $isAdult")
    }
}

fun main() {
    try {
        val user = User("Alice", -17)   // This will now be caught
        user.printInfo()
    } catch (e: IllegalArgumentException) {
        println("Caught an exception: ${e.message}")
    }

    // You can continue execution normally here
    println("Program continues without crashing.")
}
