package com.kiran.banking.data.di

import com.kiran.banking.data.repository.AccountRepositoryImpl
import com.kiran.banking.data.repository.AuthRepositoryImpl
import com.kiran.banking.data.repository.UserRepositoryImpl
import com.kiran.banking.domain.repository.AccountRepository
import com.kiran.banking.domain.repository.AuthRepository
import com.kiran.banking.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository

    @Binds
    @Singleton
    abstract fun bindAccountRepository(
        accountRepositoryImpl: AccountRepositoryImpl
    ): AccountRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository
}
