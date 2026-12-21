package com.kiran.banking.data.repository

import com.kiran.banking.domain.model.BankAccount
import com.kiran.banking.domain.repository.AccountRepository
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor() : AccountRepository {

    override suspend fun getAccounts(): List<BankAccount> {
        return listOf(
            BankAccount(
                id = "acc_001",
                accountType = "Current Account",
                maskedAccountNumber = "**** 1234",
                availableBalance = "£5,250.00",
                rawBalance = 5250.00,
                sortCode = "40-02-15"
            ),
            BankAccount(
                id = "acc_002",
                accountType = "Savings Account",
                maskedAccountNumber = "**** 5678",
                availableBalance = "£12,750.00",
                rawBalance = 12750.00,
                sortCode = "40-02-15"
            ),
            BankAccount(
                id = "acc_003",
                accountType = "Credit Card",
                maskedAccountNumber = "**** 9012",
                availableBalance = "£1,200.00",
                rawBalance = 1200.00,
                sortCode = "40-02-15"
            )
        )
    }
}
