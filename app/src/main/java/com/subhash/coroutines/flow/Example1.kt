package com.subhash.coroutines.flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    collectNumbersWithFlatMapLatest()
}

/**
 * Flow basics:
 * A Flow is a cold asynchronous stream of values that can be computed
 * asynchronously. It emits values sequentially and suspends until collected.
 */
suspend fun normalFlow() {
    val numbersFlow = flow {
        for (i in 1..5) {
            delay(500) // simulate work
            emit(i)    // emit value
        }
    }
    numbersFlow.collect { value ->
        println("Received: $value")
    }
}

/**
 * map:
 * Transforms each emitted value into another value.
 * Similar to map() on a List.
 */
suspend fun collectNumbersWithMap() {
    (1..5).asFlow()
        .map { it * it }
        .collect { println(it) }
}

/**
 * filter:
 * Filters values based on a condition.
 */
suspend fun collectNumbersWithFilter() {
    (1..10).asFlow()
        .filter { it % 2 == 0 }
        .collect { println(it) }
}

/**
 * transform:
 * More flexible than map().
 * Can emit multiple values for each input.
 */
suspend fun collectNumbersWithTransform() {
    (1..3).asFlow()
        .transform { emit("Number: $it"); emit("Square: ${it * it}") }
        .collect { println(it) }
}

/**
 * reduce:
 * Accumulates values to a single result.
 * Initial accumulator = first element.
 */
suspend fun collectNumbersWithReduce() {
    val sum = (1..5).asFlow()
        .reduce { accumulator, value -> accumulator + value }
    println("Sum: $sum")
}

/**
 * fold:
 * Similar to reduce, but starts with an initial value.
 */
suspend fun collectNumbersWithFold() {
    val sum = (1..5).asFlow()
        .fold(10) { accumulator, value -> accumulator + value }
    println("Sum: $sum")
}

/**
 * take:
 * Emits only the first N values.
 */
suspend fun collectNumbersWithTake() {
    (1..1000).asFlow()
        .take(3)
        .collect { println(it) }
}

/**
 * drop:
 * Skips the first N values, emits the rest.
 */
suspend fun collectNumbersWithDrop() {
    (1..5).asFlow()
        .drop(3)
        .collect { println(it) }
}

/**
 * combine:
 * Emits whenever either flow emits.
 * Always uses the latest value from the other flow.
 * Good for building reactive UI states.
 */
suspend fun collectNumbersWithCombine() {
    val flow1 = flowOf(1, 2, 3)
    val flow2 = flowOf("A", "B", "C")

    flow1.combine(flow2) { value1, value2 -> "$value1$value2" }
        .collect { println(it) }
}

/**
 * zip:
 * Pairs emissions one-to-one by index.
 * Waits until both flows emit the next value.
 * Result size = min(size of both flows).
 */
suspend fun collectNumbersWithZip() {
    val flowA = (1..5).asFlow()
    val flowB = flowOf("One", "Two", "Three", "Four")

    flowA.zip(flowB) { a, b -> "$a -> $b" }
        .collect { println(it) }
}

/**
 * zip with delays:
 * Demonstrates zip waiting for both flows.
 */
suspend fun collectNumbersWithZip1() {
    val numbers = (1..3).asFlow().onEach { delay(300) }
    val letters = flowOf("A", "B", "C", "D").onEach { delay(500) }

    numbers.zip(letters) { a, b -> "$a$b" }
        .collect { println(it) }
}

/**
 * combine with delays:
 * Emits whenever either flow emits.
 * Uses the latest value from the other flow.
 */
suspend fun collectNumbersWithCombine1() {
    val numbers = (1..3).asFlow().onEach { delay(300) }
    val letters = flowOf("A", "B", "C").onEach { delay(650) }

    numbers.combine(letters) { a, b -> "$a$b" }
        .collect { println(it) }
}

/**
 * merge:
 * Just interleaves emissions from multiple flows.
 * No pairing, no combining.
 * Useful for merging event streams (logs, sensors, sockets).
 */
suspend fun collectNumbersWithMerge() {
    val flow1 = (1..3).asFlow().onEach { delay(100) }
    val flow2 = flowOf("A", "B", "C").onEach { delay(200) }

    merge(flow1, flow2)
        .collect { println(it) }
}

/**
 * flatMapConcat:
 * Maps each value to a new flow and **concatenates** them sequentially.
 * Each inner flow completes before moving to the next.
 * Useful when order matters and you don't want concurrency.
 */
suspend fun collectNumbersWithFlatMapConcat() {
    (1..3).asFlow()
        .flatMapConcat { number ->
            flow {
                emit("$number: Start")
                delay(300)
                emit("$number: End")
            }
        }
        .collect { println(it) }
}

/**
 * flatMapMerge:
 * Maps each value to a new flow and **merges them concurrently**.
 * Inner flows run in parallel.
 * Useful for parallel API calls or multiple tasks at once.
 */
suspend fun collectNumbersWithFlatMapMerge() {
    (1..100).asFlow()
        .flatMapMerge { number ->
            flow {
                emit("$number: Start")
                delay(10)
                emit("$number: End")
            }
        }
        .collect { println(it) }
}

/**
 * flatMapLatest:
 * Maps each value to a new flow.
 * If a new value arrives, **cancels the previous inner flow**.
 * Very useful for **search-as-you-type** scenarios.
 */
suspend fun collectNumbersWithFlatMapLatest() {
    (1..5).asFlow()
        .onEach { delay(200) } // simulate typing/search interval
        .flatMapLatest { query ->
            flow {
                emit("Searching for $query")
                delay(500) // simulate network delay
                emit("Result for $query")
            }
        }
        .collect { println(it) }
}