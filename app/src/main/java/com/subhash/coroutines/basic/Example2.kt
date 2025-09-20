package com.subhash.coroutines.basic

import kotlinx.coroutines.*

fun main() {
    // 1. runBlocking - Blocks current thread (use for main/testing)
    runBlocking {
        println("runBlocking: ${Thread.currentThread().name}")
    }

    // 2. launch - Fire and forget, returns Job
    val job = GlobalScope.launch {
        withContext(Dispatchers.IO) {
            println("launch: ${Thread.currentThread().name}")
        }
    }

    // 3. async - Returns Deferred<T> with result
    val deferred = GlobalScope.async {
        println("async: ${Thread.currentThread().name}")
        "async result"
    }

    runBlocking {
        job.join()
        println("Async result: ${deferred.await()}")
    }
}