package com.kiran.banking.presentation.home

import com.kiran.banking.domain.model.BankAccount
import com.kiran.banking.domain.model.User

data class HomeUiState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val user: User? = null,
    val accounts: List<BankAccount> = emptyList(),
    val errorMessage: String? = null,
    val selectedAccount: BankAccount? = null
)

sealed interface HomeIntent {
    data object LoadCustomerSummary : HomeIntent
    data object RefreshCustomerSummary : HomeIntent
    data class OnAccountSelected(val account: BankAccount?) : HomeIntent
    data object OnLogoutClicked : HomeIntent
    data object OnRetryClicked : HomeIntent
}

sealed interface HomeEffect {
    data object NavigateToLogin : HomeEffect
    data class ShowToast(val message: String) : HomeEffect
}
