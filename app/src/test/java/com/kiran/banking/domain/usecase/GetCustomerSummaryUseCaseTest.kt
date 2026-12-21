package com.kiran.banking.domain.usecase

import com.kiran.banking.core.result.Result
import com.kiran.banking.domain.model.BankAccount
import com.kiran.banking.domain.model.User
import com.kiran.banking.domain.repository.AccountRepository
import com.kiran.banking.domain.repository.UserRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GetCustomerSummaryUseCaseTest {

    private lateinit var userRepository: UserRepository
    private lateinit var accountRepository: AccountRepository
    private lateinit var getCustomerSummaryUseCase: GetCustomerSummaryUseCase

    @Before
    fun setUp() {
        userRepository = mockk()
        accountRepository = mockk()
        getCustomerSummaryUseCase = GetCustomerSummaryUseCase(userRepository, accountRepository)
    }

    @Test
    fun `invoke aggregates user and accounts successfully`() = runTest {
        val mockUser = User(
            id = 1,
            name = "Kiran Punwatkar",
            username = "kiran.punwatkar",
            email = "kiran.punwatkar@gmail.com",
            phone = "+91 8055717007",
            city = "Mumbai",
            companyName = "KPMG"
        )
        val mockAccounts = listOf(
            BankAccount("1", "Current Account", "**** 1234", "£5,250.00", "£", 5250.0)
        )

        coEvery { userRepository.getCustomer() } returns Result.Success(mockUser)
        coEvery { accountRepository.getAccounts() } returns mockAccounts

        val result = getCustomerSummaryUseCase()

        assertTrue(result is Result.Success)
        val summary = (result as Result.Success).data
        assertEquals("Kiran Punwatkar", summary.user.name)
        assertEquals(1, summary.accounts.size)
        assertEquals("Current Account", summary.accounts.first().accountType)
    }

    @Test
    fun `invoke returns Error when userRepository fails`() = runTest {
        coEvery { userRepository.getCustomer() } returns Result.Error(500, "Network error")

        val result = getCustomerSummaryUseCase()

        assertTrue(result is Result.Error)
        val error = result as Result.Error
        assertEquals(500, error.code)
        assertEquals("Network error", error.message)
    }
}
