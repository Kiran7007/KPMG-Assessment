package com.kiran.banking.domain.usecase

import com.kiran.banking.core.result.Result
import com.kiran.banking.domain.repository.AuthRepository
import javax.inject.Inject

sealed interface LoginValidationResult {
    data object Success : LoginValidationResult
    data class ValidationError(val usernameError: String? = null, val passwordError: String? = null) : LoginValidationResult
    data class AuthError(val message: String) : LoginValidationResult
}

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(username: String, password: String): LoginValidationResult {
        val trimmedUsername = username.trim()
        val trimmedPassword = password.trim()

        var usernameErr: String? = null
        var passwordErr: String? = null

        if (trimmedUsername.isEmpty()) {
            usernameErr = "Username is required"
        }
        if (trimmedPassword.isEmpty()) {
            passwordErr = "Password is required"
        }

        if (usernameErr != null || passwordErr != null) {
            return LoginValidationResult.ValidationError(usernameErr, passwordErr)
        }

        return when (val result = authRepository.login(trimmedUsername, trimmedPassword)) {
            is Result.Success -> LoginValidationResult.Success
            is Result.Error -> LoginValidationResult.AuthError(result.message)
        }
    }
}
