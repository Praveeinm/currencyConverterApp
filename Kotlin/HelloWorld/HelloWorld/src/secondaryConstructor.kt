//SECONDARY CONSTRUCTOR
//--------------------------------------------------------------------------------------------
/*
->Defined inside the class body using the constructor keyword.

->Can provide alternative ways to instantiate the class.

->Must delegate to the primary constructor (if it exists).

->If your class has a primary constructor,
  every secondary constructor must delegate to it either directly or indirectly.

*/

//Direct Delegation
//This means calling the primary constructor from the secondary constructor using : this(...).

class Person3(val name3: String) {
    constructor(name: String, age: Int) : this(name) {
        println("Secondary constructor with age")
    }
}

//Indirect Delegation
/*->A secondary constructor can delegate to another secondary constructor,
->which in turn delegates to the primary one.*/

class Person2(val name2: String) {
    constructor(name2: String, age2: Int, address: String) : this(name2, age2) {
        println("Another constructor")
    }

    constructor(name2: String, age2: Int) : this(name2) {
        println("Second-level delegation")
    }
}

fun main() {
    println("Creating Person:")
    val person = Person3("Alice", 30)

    println("\nCreating Person2:")
    val person2 = Person2("Bob", 25, "New York")
}

