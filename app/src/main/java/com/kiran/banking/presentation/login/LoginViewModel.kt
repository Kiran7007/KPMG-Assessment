package com.kiran.banking.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kiran.banking.domain.usecase.LoginUseCase
import com.kiran.banking.domain.usecase.LoginValidationResult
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
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _effect = Channel<LoginEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun processIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.OnUsernameChanged -> {
                _uiState.update {
                    it.copy(
                        username = intent.username,
                        usernameError = null,
                        generalError = null
                    )
                }
            }
            is LoginIntent.OnPasswordChanged -> {
                _uiState.update {
                    it.copy(
                        password = intent.password,
                        passwordError = null,
                        generalError = null
                    )
                }
            }
            LoginIntent.OnTogglePasswordVisibility -> {
                _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }
            LoginIntent.OnLoginClicked -> {
                performLogin()
            }
            LoginIntent.OnClearErrors -> {
                _uiState.update { it.copy(usernameError = null, passwordError = null, generalError = null) }
            }
        }
    }

    private fun performLogin() {
        val currentState = _uiState.value
        _uiState.update { it.copy(isLoading = true, usernameError = null, passwordError = null, generalError = null) }

        viewModelScope.launch {
            when (val result = loginUseCase(currentState.username, currentState.password)) {
                is LoginValidationResult.Success -> {
                    _uiState.update { it.copy(isLoading = false) }
                    _effect.send(LoginEffect.NavigateToHome)
                }
                is LoginValidationResult.ValidationError -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            usernameError = result.usernameError,
                            passwordError = result.passwordError
                        )
                    }
                }
                is LoginValidationResult.AuthError -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            generalError = result.message
                        )
                    }
                }
            }
        }
    }
}
