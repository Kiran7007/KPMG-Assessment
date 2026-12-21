package com.kiran.banking.domain.model

data class User(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    val city: String,
    val companyName: String
)
