package com.kiran.banking.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Login : Screen("login")
    data object Main : Screen("main")
}

sealed class BottomNavTab(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    data object Home : BottomNavTab("home_tab", "Home", Icons.Default.Home)
    data object Payments : BottomNavTab("payments_tab", "Payments", Icons.AutoMirrored.Filled.Send)
    data object Cards : BottomNavTab("cards_tab", "Cards", Icons.Default.ShoppingCart)
    data object Profile : BottomNavTab("profile_tab", "Profile", Icons.Default.AccountBox)
}
