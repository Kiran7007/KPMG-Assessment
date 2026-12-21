package com.kiran.banking.presentation.login

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val usernameError: String? = null,
    val passwordError: String? = null,
    val isLoading: Boolean = false,
    val generalError: String? = null
)

sealed interface LoginIntent {
    data class OnUsernameChanged(val username: String) : LoginIntent
    data class OnPasswordChanged(val password: String) : LoginIntent
    data object OnTogglePasswordVisibility : LoginIntent
    data object OnLoginClicked : LoginIntent
    data object OnClearErrors : LoginIntent
}

sealed interface LoginEffect {
    data object NavigateToHome : LoginEffect
}
