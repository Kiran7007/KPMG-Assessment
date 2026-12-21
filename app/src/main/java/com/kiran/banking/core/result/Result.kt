package com.kiran.banking.core.result

sealed interface Result<out T> {
    data class Success<T>(val data: T) : Result<T>
    data class Error(val code: Int, val message: String) : Result<Nothing>
}
