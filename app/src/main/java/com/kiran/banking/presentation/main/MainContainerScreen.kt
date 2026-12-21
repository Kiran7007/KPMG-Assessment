package com.kiran.banking.presentation.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.kiran.banking.presentation.cards.CardsScreen
import com.kiran.banking.presentation.home.HomeScreen
import com.kiran.banking.presentation.home.HomeViewModel
import com.kiran.banking.presentation.navigation.BottomNavTab
import com.kiran.banking.presentation.payments.PaymentsScreen
import com.kiran.banking.presentation.profile.ProfileScreen

@Composable
fun MainContainerScreen(
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    homeViewModel: HomeViewModel = hiltViewModel()
) {
    val tabs = listOf(
        BottomNavTab.Home,
        BottomNavTab.Payments,
        BottomNavTab.Cards,
        BottomNavTab.Profile
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEach { tab ->
                    val selected = currentRoute == tab.route
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            if (currentRoute != tab.route) {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.title
                            )
                        },
                        label = { Text(tab.title) }
                    )
                }
            }
        },
        modifier = modifier
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavTab.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavTab.Home.route) {
                HomeScreen(
                    viewModel = homeViewModel,
                    onNavigateToLogin = onNavigateToLogin
                )
            }
            composable(BottomNavTab.Payments.route) {
                PaymentsScreen()
            }
            composable(BottomNavTab.Cards.route) {
                CardsScreen()
            }
            composable(BottomNavTab.Profile.route) {
                ProfileScreen(
                    viewModel = homeViewModel,
                    onNavigateToLogin = onNavigateToLogin
                )
            }
        }
    }
}
