package com.kiran.banking.data.repository

import com.kiran.banking.core.result.Result
import com.kiran.banking.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor() : AuthRepository {

    private val _isLoggedIn = MutableStateFlow(false)

    override suspend fun login(username: String, password: String): Result<Boolean> {
        return if ((username == "kiran.punwatkar" || username == "testuser") && password == "Password123") {
            _isLoggedIn.value = true
            Result.Success(true)
        } else {
            Result.Error(401, "Invalid username or password. Please try again.")
        }
    }

    override suspend fun logout() {
        _isLoggedIn.value = false
    }

    override fun isLoggedIn(): Flow<Boolean> = _isLoggedIn.asStateFlow()
}
