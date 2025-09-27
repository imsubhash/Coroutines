package com.subhash.coroutines.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

val a = 5
val c = 5
const val b = "aaa"
val d = b // "aaa"

fun main() = runBlocking {
    val a = 5
    val c = 5
    val d = a * c

    retryFlow().collect { println(it) }
}

fun safeFlow(): Flow<Int> = flow {
    emit(1)
    emit(2)
    throw RuntimeException("Something went wrong!")
    emit(3)
}.catch { e ->
    println("Caught exception: ${e.message}")
    emit(-1) // emit fallback value
}

fun completionFlow(): Flow<Int> = flow {
    emit(1)
    emit(2)
    throw RuntimeException("Oops")
}.catch { e ->
    println("Caught: ${e.message}")
}.onCompletion { cause ->
    if (cause != null) println("Flow completed with error: ${cause.message}")
    else println("Flow completed successfully")
}

suspend fun demonstrateCatchAndOnCompletionOrder() {
    println("=== Flow with catch and onCompletion ===")

    flow {
        println("Emitting 1")
        emit(1)
        println("Emitting 2")
        emit(2)
        println("About to throw exception")
        throw RuntimeException("Test Exception")
    }
        .onCompletion { cause ->
            if (cause != null) {
                println("Inside onCompletion with cause: ${cause.message}")
            } else {
                println("Inside onCompletion: Flow completed successfully")
            }
        }
        .catch { e ->
            println("Inside catch: ${e.message}")
            emit(-1) // fallback value after exception
        }

        .collect { value ->
            println("Collected: $value")
        }
}

fun retryFlow(): Flow<Int> = flow {
    emit(1)
    if (System.currentTimeMillis() % 2 == 0L) throw RuntimeException("Random failure")
    emit(2)
}.retry(3) { e ->
    println("Retrying because of ${e.message}")
    true // continue retrying
}
