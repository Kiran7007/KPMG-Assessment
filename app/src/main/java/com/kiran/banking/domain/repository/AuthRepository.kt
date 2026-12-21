package com.kiran.banking.domain.repository

import com.kiran.banking.core.result.Result
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<Boolean>
    suspend fun logout()
    fun isLoggedIn(): Flow<Boolean>
}
