package com.kiran.banking.domain.model

data class BankAccount(
    val id: String,
    val accountType: String,
    val maskedAccountNumber: String,
    val availableBalance: String,
    val currencySymbol: String = "£",
    val rawBalance: Double,
    val sortCode: String = "40-02-15"
)
