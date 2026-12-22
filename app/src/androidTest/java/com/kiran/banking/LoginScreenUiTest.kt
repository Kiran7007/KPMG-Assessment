package com.kiran.banking

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.kiran.banking.presentation.login.LoginContent
import com.kiran.banking.presentation.login.LoginUiState
import com.kiran.banking.ui.theme.KpmgTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginScreenUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_displaysElements() {
        composeTestRule.setContent {
            KpmgTheme {
                LoginContent(
                    state = LoginUiState(),
                    onIntent = {}
                )
            }
        }

        // Verify welcome text and login button are displayed
        composeTestRule.onNodeWithText("Welcome Back").assertExists()
        composeTestRule.onNodeWithText("Log In").assertExists()
    }
}
