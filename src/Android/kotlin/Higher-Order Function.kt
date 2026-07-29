package Android.kotlin

/*
=========================================
Higher-Order Function in Kotlin
=========================================

Definition:
A Higher-Order Function is a function that
1. Takes another function as a parameter
OR
2. Returns another function.

In Kotlin, functions are first-class citizens,
which means they can be stored in variables,
passed as parameters, and returned from functions.

-----------------------------------------
Real-Life Example
-----------------------------------------

Imagine ordering food from Swiggy/Zomato.

Restaurant -> Prepares Food
Delivery Boy -> Delivers Food

The restaurant doesn't know who the delivery person is.
It simply accepts a "delivery action".

Similarly,
A Higher-Order Function accepts another function
(action) and executes it.

-----------------------------------------
Syntax
-----------------------------------------

fun functionName(
    operation: (Int, Int) -> Int
) {
}

(Int, Int) -> Int

Means

• Takes two Int values
• Returns one Int

*/
class HigherOrderFunction {

    // Higher-Order Function
    fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {

        println("Inside calculate()")
        println("a = $a")
        println("b = $b")

        return operation(a, b)
    }
}

fun main() {

    val higherOrder = HigherOrderFunction()

    // Passing Addition Function
    val addResult = higherOrder.calculate(10, 20) { x, y ->

        println("Performing Addition")

        x + y
    }

    println("Addition = $addResult")


    // Passing Multiplication Function
    val multiplyResult = higherOrder.calculate(10, 20) { x, y ->

        println("Performing Multiplication")

        x * y
    }

    println("Multiplication = $multiplyResult")

    // Passing  Subtraction Function
     val SubtractionResult =higherOrder.calculate(10,20){ x ,y->
         println("Performing Multiplication")
         x -y
     }
    println("Subtraction = $SubtractionResult")


    // Passing  Subtraction Function
    val divisionResult =higherOrder.calculate(10,20){ x ,y->
        println("Performing divisionResult")
        x / y
    }
    println("divisionResult = $divisionResult")



}

/*Interview Follow-Up Questions
Q1. What is a lambda?

Answer: A lambda is an anonymous function (a function without a name) that can be passed as an argument.

Example:

val sum = { a: Int, b: Int -> a + b }
Q2. Why are Higher-Order Functions useful?

Answer:

Reduce duplicate code.
Improve code reusability.
Make code cleaner and easier to maintain.
Widely used with Kotlin collections, Coroutines, and Android callbacks.
Q3. Name some Kotlin Higher-Order Functions.

Examples:

map()
filter()
forEach()
reduce()
fold()
sortedBy()
let()
also()
apply()
run()
Interview Answer (30-second version)

"A Higher-Order Function is a function that either takes another function as a parameter
 or returns a function. Kotlin uses this feature extensively with lambdas. It helps write
  reusable and clean code. In Android, I use Higher-Order Functions in setOnClickListener,
  RecyclerView item click callbacks, Coroutines (launch), and collection operations like map() and filter()."

   Interviewers often ask: "Where have you used Higher-Order Functions in Android?"

You can answer:

button.setOnClickListener { }
RecyclerView item click callbacks
list.map { }
list.filter { }
list.forEach { }
launch { } in Coroutines
let, run, apply, also, with


  */

