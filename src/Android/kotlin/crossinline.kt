package Android.kotlin
/*
crossinline

What is crossinline in Kotlin?
Answer

crossinline is used with inline functions to prevent a lambda from using a non-local return.

In simple words:

crossinline means: "You cannot use return to exit from the calling function inside this lambda."

First, understand non-local return

Without crossinline:

inline fun execute(action: () -> Unit) {
    action()
}

fun test() {
    execute {
        println("Hello")
        return      // Returns from test()
    }

    println("World")   // This will never execute
}

fun main() {
    test()
}*/


inline fun execute(crossinline action: () -> Unit) {
    action()
}

fun test() {

    execute {

        println("Hello")

        // return   ❌ Compilation Error

    }

    println("World")
}

fun main() {
    test()
}