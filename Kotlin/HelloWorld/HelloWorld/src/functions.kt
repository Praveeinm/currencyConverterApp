fun main(){
    println("Sum of Numbers = "+add(2,3))
//----------------------------------------------------------------------------------------------------------//
    println("\n")
//---------------------------------------------------------------------------------------------------------//
    greet("Alice")     // Hello, Alice!
    greet()            // Hello, Guest!
    println("\n")
//---------------------------------------------------------------------------------------------------------//
    displayInfo(age = 25, name = "Bob")

}

// to add two numbers with return type "Int"
fun add(a: Int, b: Int): Int {
    return a + b
}

//Single-Expression Functions
fun greet(name: String = "Guest") {
    println("Hello, $name!")
}

// Named Arguments
fun displayInfo(name: String, age: Int) {
    println("$name is $age years old.")
}



