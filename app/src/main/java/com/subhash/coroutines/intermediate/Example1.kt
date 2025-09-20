package com.subhash.coroutines.intermediate
import kotlinx.coroutines.*


fun main() = runBlocking {
    val job = async {
        try {
            println("Starting task...")
            delay(500)
            throw RuntimeException("Something went wrong!")
        } catch (e: Exception) {
            println("Caught exception: ${e.message}")
        } finally {
            println("Cleanup done ✅")
        }
    }
}
