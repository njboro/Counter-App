package com.example.counterapp

import kotlinx.coroutines.runBlocking
import org.junit.Test

class DemoAPICallTest {

    @Test
    fun runDemo() = runBlocking {
        val repository = UserRepository()
        repository.fetchUser(1).collect { result ->
            when (result) {
                is ApiResult.Loading -> {
                    println("... Loading user data ...")
                }
                is ApiResult.Success -> {
                    println("Success! User: ${result.data.name}")
                }
                is ApiResult.Error -> {
                    println("Error occurred: ${result.message}")
                }
            }
        }
    }
}
