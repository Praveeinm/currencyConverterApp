
fun main(){
    greets("Alice")
    greets("Bob", 30)
    println("|------------------------------------|")
    println(square(5))       // Output: 25
    println(square(3.14))    // Output: 9.8596
    println("|--------------------------------------|")

    printInfo("Alice")


}
// Overloading by Number of Parameters
fun greets(name: String) {
    println("Hello, $name!")
}

fun greets(name: String, age: Int) {
    println("Hello, $name! You are $age years old.")
}


//Overloading by Parameter Type
fun square(x: Int): Int {
    return x * x
}

fun square(x: Double): Double {
    return x * x
}

//Default Arguments
fun printInfo(name: String, age: Int = 0) {
    println("Name: $name, Age: $age")
}
