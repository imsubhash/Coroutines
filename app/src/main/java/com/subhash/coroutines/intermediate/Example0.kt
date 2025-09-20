package com.subhash.coroutines.intermediate

import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        launch {
            while (true) {
                delay(100)
                println("Child 1 running..")
            }
        }
        launch {
            delay(1000)
            println("Child 2 done")
        }
    }
    delay(500)
    job.cancel()
    println("Parent cancelled")
}