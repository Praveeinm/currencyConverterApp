/*
A class is a blueprint for creating objects. It can contain:
->Properties (variables)
->Methods (functions)

*/
class Person{
    var name ="Hello"
    var age=10

    fun greet(){
        println("Hello $name")
    }
    fun getAge(){
        println("$name's age is $age")
    }
}

fun main(){
    val obj1 =  Person()
    obj1.name="Praveein"
    obj1.age=22

    obj1.greet()
    obj1.getAge()

    val obj2 =Person()
    obj2.greet()

}