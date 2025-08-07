/*CONSTRUCTOR
-----------------------------------------------------------------------
A constructor is a special function used to create
and initialize an instance of a class.
It sets up the initial state of an object.
*/





/*
PRIMARY CONSTRUCTOR
----------------------------------------------------------------------------
A primary constructor is a concise way to declare and
initialize class properties directly in the class header
(i.e., the line where the class is defined).
*/

/* What Primary Constructor Do
It initializes an instance of the class.

It declares parameters that can be used to initialize properties.

Important: The class header itself cannot contain any runnable code — it only declares parameters.
*/

//Syntax
//class ClassName(val property1: Type1, var property2: Type2)

//example code
class Animal(val species : String,var weight:Int){

    fun DisplayInfo(){
        println("Species =\"$species\"\nweight=\"$weight\"")
        print("\n")
    }

    fun feed(amount: Int) {
        weight += amount
        println("$species has been fed. New weight: $weight kg")
        println("\n")
    }

}


fun main(){

    val dog = Animal("kitty",100)
    dog.DisplayInfo()
    dog.feed(100)

    val cat = Animal("chiiti",50)
    cat.DisplayInfo()
    cat.feed(50)

}