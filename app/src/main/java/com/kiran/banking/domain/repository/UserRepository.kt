package com.kiran.banking.domain.repository

import com.kiran.banking.core.result.Result
import com.kiran.banking.domain.model.User

interface UserRepository {
    suspend fun getCustomer(): Result<User>
}
