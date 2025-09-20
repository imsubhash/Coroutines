package com.subhash.coroutines.intermediate
import kotlinx.coroutines.*

fun main() = runBlocking {
    supervisorScope {
        val task1 = async {
            delay(1000)
            "Task1 success ✅"
        }

        val task2 = async {
            delay(500)
            throw RuntimeException("Task2 failed ❌")
        }

        val task3 = async {
            delay(500)
            "Task3 success ✅"
        }

        try {
            println("Result1: ${task1.await()}")
        } catch (e: Exception) {
            println("Caught exception safely: ${e.message}")
        }

        try {
            println("Result2: ${task2.await()}")
        } catch (e: Exception) {
            println("Caught exception safely: ${e.message}")
        }

        try {
            println("Result3: ${task3.await()}")
        } catch (e: Exception) {
            println("Caught exception safely: ${e.message}")
        }

    }
}
