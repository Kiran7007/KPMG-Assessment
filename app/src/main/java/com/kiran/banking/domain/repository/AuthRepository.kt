package com.kiran.banking.domain.repository

import com.kiran.banking.core.result.Result

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<Boolean>
}
