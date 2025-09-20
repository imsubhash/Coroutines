package com.subhash.coroutines.advance

import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

suspend fun fetchUser(): String {
    delay(1000)
    return "User(id=101, name=Subhash)"
}

suspend fun fetchOrders(): String {
    delay(1500)
    return "Orders([1, 2, 3])"
}

suspend fun fetchRecommendations(): String {
    delay(500)
    return "Recommendations([Book, Laptop])"
}

// Sequential Execution

//fun main() = runBlocking {
//    val time = measureTimeMillis {
//        val user = fetchUser()
//        val orders = fetchOrders()
//        val recs = fetchRecommendations()
//
//        println("Sequential Result: $user | $orders | $recs")
//    }
//    println("⏱ Time taken: $time ms")
//}

// Parallel Execution

//fun main() = runBlocking {
//    val time = measureTimeMillis {
//        val userDeferred = async { fetchUser() }
//        val ordersDeferred = async { fetchOrders() }
//        val recsDeferred = async { fetchRecommendations() }
//
//        val user = userDeferred.await()
//        println(user)
//        val recs = recsDeferred.await()
//        println(recs)
//        val orders = ordersDeferred.await()
//        println(orders)
//
//
////        println("Parallel Result: $user | $orders | $recs")
//    }
//    println("⏱ Time taken: $time ms")
//}


// Hybrid (Sequential + Parallel)
fun main() = runBlocking {
    val time = measureTimeMillis {
        val user = fetchUser() // sequential first

        val ordersDeferred = async { fetchOrders() }
        val recsDeferred = async { fetchRecommendations() }

        val orders = ordersDeferred.await()
        val recs = recsDeferred.await()

        println("Hybrid Result: $user | $orders | $recs")
    }
    println("⏱ Time taken: $time ms")
}