package com.kiran.banking.data.repository

import com.kiran.banking.core.result.Result
import com.kiran.banking.data.api.UserApi
import com.kiran.banking.data.api.dto.toDomain
import com.kiran.banking.domain.model.User
import com.kiran.banking.domain.repository.UserRepository
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: UserApi
) : UserRepository {

    override suspend fun getCustomer(): Result<User> = try {
        val response = api.getUsers()
        val body = response.body()
        if (response.isSuccessful && !body.isNullOrEmpty()) {
            Result.Success(body.first().toDomain())
        } else {
            Result.Error(
                response.code(),
                response.message().ifEmpty { "Failed to fetch customer information" }
            )
        }
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.Error(0, e.message.orEmpty().ifEmpty { "Network connection failed" })
    }
}
