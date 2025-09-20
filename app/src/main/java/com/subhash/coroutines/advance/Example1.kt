package com.subhash.coroutines.advance



import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        var i = 0
        while (true) {
            println("Working on task $i ...")
            delay(500) // cancellable suspension point
            i++
        }
    }

    delay(2000) // let it run for 2 sec
    println("Cancelling job...")
    job.cancel()  // request cancellation
    job.join()    // wait for it to finish
    println("Job cancelled ✅")
}

//fun main() = runBlocking {
//    val job = launch {
//        var i = 0
//        while (true) {
//            println("Working $i ...") // runs endlessly
//            i++
//        }
//    }
//
//    delay(1000)
//    println("Trying to cancel job...")
//    job.cancel()
//    job.join()
//    println("Will never print, coroutine stuck ❌")
//}
