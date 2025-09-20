package com.subhash.coroutines.intermediate
import kotlinx.coroutines.*


fun main() = runBlocking {
    val deferredResult = async {
        println("Async coroutine started")
        if (true) { // Simulate an error condition
            throw IllegalStateException("Something went wrong in async!")
        }
        "Success"
    }

    try {
        val result = deferredResult.await()
        println("Result: $result")
    } catch (e: Exception) {
        println("Caught exception: ${e.message}")
    }
    println("Main coroutine finished")
}