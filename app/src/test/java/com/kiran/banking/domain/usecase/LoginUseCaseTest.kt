package com.kiran.banking.domain.usecase

import com.kiran.banking.core.result.Result
import com.kiran.banking.domain.repository.AuthRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LoginUseCaseTest {

    private lateinit var authRepository: AuthRepository
    private lateinit var loginUseCase: LoginUseCase

    @Before
    fun setUp() {
        authRepository = mockk()
        loginUseCase = LoginUseCase(authRepository)
    }

    @Test
    fun `invoke with empty username returns validation error`() = runTest {
        val result = loginUseCase("", "Password123")
        assertTrue(result is LoginValidationResult.ValidationError)
        val validationError = result as LoginValidationResult.ValidationError
        assertEquals("Username is required", validationError.usernameError)
    }

    @Test
    fun `invoke with empty password returns validation error`() = runTest {
        val result = loginUseCase("kiran.punwatkar", "")
        assertTrue(result is LoginValidationResult.ValidationError)
        val validationError = result as LoginValidationResult.ValidationError
        assertEquals("Password is required", validationError.passwordError)
    }

    @Test
    fun `invoke with valid credentials calls repository and succeeds`() = runTest {
        coEvery { authRepository.login("kiran.punwatkar", "Password123") } returns Result.Success(true)

        val result = loginUseCase("kiran.punwatkar", "Password123")
        assertEquals(LoginValidationResult.Success, result)
    }

    @Test
    fun `invoke with invalid credentials returns AuthError`() = runTest {
        coEvery { authRepository.login("wronguser", "wrongpass") } returns Result.Error(401, "Invalid username or password")

        val result = loginUseCase("wronguser", "wrongpass")
        assertTrue(result is LoginValidationResult.AuthError)
        val authError = result as LoginValidationResult.AuthError
        assertEquals("Invalid username or password", authError.message)
    }
}
