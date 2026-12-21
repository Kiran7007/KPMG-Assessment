package com.kiran.banking.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kiran.banking.core.result.Result
import com.kiran.banking.domain.usecase.GetCustomerSummaryUseCase
import com.kiran.banking.domain.usecase.LogoutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getCustomerSummaryUseCase: GetCustomerSummaryUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _effect = Channel<HomeEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    init {
        processIntent(HomeIntent.LoadCustomerSummary)
    }

    fun processIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.LoadCustomerSummary -> loadCustomerSummary(isPullToRefresh = false)
            HomeIntent.RefreshCustomerSummary -> loadCustomerSummary(isPullToRefresh = true)
            is HomeIntent.OnAccountSelected -> {
                _uiState.update { it.copy(selectedAccount = intent.account) }
            }
            HomeIntent.OnLogoutClicked -> performLogout()
            HomeIntent.OnRetryClicked -> loadCustomerSummary(isPullToRefresh = false)
        }
    }

    private fun loadCustomerSummary(isPullToRefresh: Boolean) {
        if (isPullToRefresh) {
            _uiState.update { it.copy(isRefreshing = true, errorMessage = null) }
        } else {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        }

        viewModelScope.launch {
            when (val result = getCustomerSummaryUseCase()) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isRefreshing = false,
                            user = result.data.user,
                            accounts = result.data.accounts,
                            errorMessage = null
                        )
                    }
                }
                is Result.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isRefreshing = false,
                            errorMessage = result.message.ifEmpty { "Failed to load account information. Please try again." }
                        )
                    }
                }
            }
        }
    }

    private fun performLogout() {
        viewModelScope.launch {
            logoutUseCase()
            _effect.send(HomeEffect.NavigateToLogin)
        }
    }
}
