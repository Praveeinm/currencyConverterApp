import sun.jvm.hotspot.interpreter.Bytecodes.name

/*
-> All classes are implicitly inherits from 'Any' class

-> By default all classes are final

-> To make it inheritable use keyword 'open' (Eg:: ''open class Base'' )


 -----------------------------------------------------------------------------------------------------------------
// BASIC SYNTAX //

open class Parent {
    fun greet() {
        println("Hello from Parent")
    }
}

class Child : Parent() {
    fun sayBye() {
        println("Bye from Child")
    }
}

 */

// Base class Robot

open class Robot(val name: String){
    open fun walk(){
        println("$name is walking")
    }

    open fun talk(){
        println("$name is talking")
    }
}

class fireRobot(name:String): Robot(name){

    fun action(){
        println("$name is firing")
    }

}

class flyRobot(name:String):Robot(name){
    fun action(){
        println("$name is flying")
    }
}

class waterRobot(name:String):Robot(name){
    fun action(){
        super.walk()
        println("$name is watering")
    }
}


fun main(){
    val robotW = waterRobot("waterRobot")
    robotW.action()
}