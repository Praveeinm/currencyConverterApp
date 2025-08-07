fun main(){
    val name="praveein"
    //when as an expression (returning a value)
    when(name){
        "praveein"->println("name is $name")
        "anything"->println("name is \"anything\"")
        null-> println("name is $name")
        else -> "nothing"

    }

    //when without argument (like if-else chain)
    val inp="Hello"
    val out = when{
        inp=="hello"->"hi"
        inp=="hi"->"Hello"
        else->"Nothing"
    }
    println(inp)

  //  Using multiple conditions per branch

    val x = 3
    when (x) {
        0, 1 -> println("x is 0 or 1")
        in 2..5 -> println("x is between 2 and 5")
        !in 6..10 -> println("x is not between 6 and 10")
        else -> println("x is something else")
    }

    //Function-style when without else using exhaustiveness
    fun getDayName(day: Int): String = when (day) {
        1 -> "Monday"
        2 -> "Tuesday"
        else -> "Invalid"
    }


}