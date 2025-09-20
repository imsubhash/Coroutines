package com.subhash.coroutines.intermediate
import kotlinx.coroutines.*

fun main() = runBlocking {
    val task1 = async {
        delay(1000)
        "Task1 success ✅"
    }

    val task2 = async {
        delay(500)
        throw IllegalStateException("Task2 failed ❌")
    }

    try {
        val result2 = task2.await() // throws here
        val result1 = task1.await()
        println("Results: $result1 & $result2")
    } catch (e: Exception) {
        println("Caught exception: ${e.message}")
    }
}


