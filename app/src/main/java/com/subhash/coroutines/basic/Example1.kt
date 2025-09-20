package com.subhash.coroutines.basic

import kotlinx.coroutines.*

fun main() = runBlocking {
    println("=== Launch (Fire and Forget) ===")
    val job = launch {
        delay(1000)
        println("Launch completed")
    }
    println("Launch started")
    job.join() // Wait for completion

    println("\n=== Async (Returns Result) ===")
    val deferred = async {
        delay(1000)
        println("Async working...")
        "Result from async" // Returns value
    }
    val result = deferred.await() // Get result
    println("Got result: $result")
}