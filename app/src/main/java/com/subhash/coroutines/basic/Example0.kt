package com.subhash.coroutines.basic

fun main() {
    Thread {
        // Blocks OS thread
        Thread.sleep(1000)
        println("Thread completed")
    }.start()
}