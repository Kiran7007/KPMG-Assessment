package com.kiran.banking.domain.model

data class CustomerSummary(
    val user: User,
    val accounts: List<BankAccount>
)
