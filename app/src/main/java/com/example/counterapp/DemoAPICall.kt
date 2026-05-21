package com.example.counterapp

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

sealed class ApiResult<out T> {
    data object Loading: ApiResult<Nothing>()
    data class Success<out T>(val data: T) : ApiResult<T>()
    data class Error(val message: String, val exception: Exception? = null) : ApiResult<Nothing>()
}

data class User(
    val id: Int,
    val name: String,
    val email: String
)

//Mock Api Implementation

class UserRepository {

    suspend fun fetchUser(userId: Int) : Flow<ApiResult<User>> = flow {
        //Emit Loading state
        emit(ApiResult.Loading)

        //Simulate network delay
        delay(2000)

        try {
            //Simulate a successful response
            if (userId == 1) {
                val mockUser = User(1, "Nabajyoti", "naba.boro.2026@gmail.com")
                emit(ApiResult.Success(mockUser))
            } else {
                //Simulate "Not Found" error
                emit(ApiResult.Error("User not found"))
            }
        } catch (e: Exception) {
            emit(ApiResult.Error("Network failure", e))
        }
    }

}
