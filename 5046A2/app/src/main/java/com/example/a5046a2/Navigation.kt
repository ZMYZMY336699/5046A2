package com.example.a5046a2

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a5046a2.screens.AddEditRecordScreen
import com.example.a5046a2.screens.ChartScreen
import com.example.a5046a2.screens.HistoryScreen
import com.example.a5046a2.screens.HomeScreen
import com.example.a5046a2.screens.LoginScreen
import com.example.a5046a2.screens.ProfileScreen
import com.example.a5046a2.screens.RegisterScreen

enum class Destination(val route: String) {
    LOGIN("login"),
    REGISTER("register"),
    HOME("home"),
    ADD_EDIT("add_edit"),
    HISTORY("history"),
    CHART("chart"),
    PROFILE("profile")
}

@Composable
fun Navigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = currentRoute in listOf(
        Destination.HOME.route,
        Destination.HISTORY.route,
        Destination.CHART.route,
        Destination.PROFILE.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    listOf(
                        Triple(Destination.HOME, Icons.Default.Home, "Home"),
                        Triple(Destination.HISTORY, Icons.Default.FavoriteBorder, "History"),
                        Triple(Destination.CHART, Icons.Default.BarChart, "Chart"),
                        Triple(Destination.PROFILE, Icons.Default.Person, "Profile")
                    ).forEach { (dest, icon, label) ->
                        NavigationBarItem(
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label) },
                            selected = currentRoute == dest.route,
                            onClick = {
                                navController.navigate(dest.route) {
                                    launchSingleTop = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Destination.LOGIN.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Destination.LOGIN.route) {
                LoginScreen(
                    onLoginClick = { navController.navigate(Destination.HOME.route) },
                    onRegisterClick = { navController.navigate(Destination.REGISTER.route) }
                )
            }
            composable(Destination.REGISTER.route) {
                RegisterScreen(onRegisterClick = { navController.navigate(Destination.HOME.route) })
            }
            composable(Destination.HOME.route) {
                HomeScreen(onAddClick = { navController.navigate(Destination.ADD_EDIT.route) })
            }
            composable(Destination.ADD_EDIT.route) {
                AddEditRecordScreen(onSaveClick = { navController.popBackStack() })
            }
            composable(Destination.HISTORY.route) {
                HistoryScreen(onEditClick = { navController.navigate(Destination.ADD_EDIT.route) })
            }
            composable(Destination.CHART.route) { ChartScreen() }
            composable(Destination.PROFILE.route) { ProfileScreen() }
        }
    }
}