package com.kiran.banking.domain.usecase

import com.kiran.banking.core.result.Result
import com.kiran.banking.domain.model.CustomerSummary
import com.kiran.banking.domain.repository.AccountRepository
import com.kiran.banking.domain.repository.UserRepository
import javax.inject.Inject

class GetCustomerSummaryUseCase @Inject constructor(
    private val userRepository: UserRepository,
    private val accountRepository: AccountRepository
) {
    suspend operator fun invoke(): Result<CustomerSummary> {
        return when (val userResult = userRepository.getCustomer()) {
            is Result.Success -> {
                val accounts = accountRepository.getAccounts()
                Result.Success(
                    CustomerSummary(
                        user = userResult.data,
                        accounts = accounts
                    )
                )
            }
            is Result.Error -> {
                Result.Error(userResult.code, userResult.message)
            }
        }
    }
}
