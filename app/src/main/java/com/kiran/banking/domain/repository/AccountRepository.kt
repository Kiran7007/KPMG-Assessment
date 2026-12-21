package com.kiran.banking.domain.repository

import com.kiran.banking.domain.model.BankAccount

interface AccountRepository {
    suspend fun getAccounts(): List<BankAccount>
}
