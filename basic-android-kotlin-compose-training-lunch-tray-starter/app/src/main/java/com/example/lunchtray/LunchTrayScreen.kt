package com.example.lunchtray

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.lunchtray.datasource.DataSource
import com.example.lunchtray.ui.AccompanimentMenuScreen
import com.example.lunchtray.ui.CheckoutScreen
import com.example.lunchtray.ui.EntreeMenuScreen
import com.example.lunchtray.ui.OrderViewModel
import com.example.lunchtray.ui.SideDishMenuScreen
import com.example.lunchtray.ui.StartOrderScreen

enum class Screen(val route: String, val title: String) {
    Start("start", "Lunch Tray"),
    EntreeMenu("entree_menu", "Entree Menu"),
    SideDishMenu("side_dish_menu", "Side Dish Menu"),
    AccompanimentMenu("accompaniment_menu", "Accompaniment Menu"),
    Checkout("checkout", "Checkout")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LunchTrayAppBar(navController: NavHostController, currentScreen: Screen?) {
    TopAppBar(
        title = {
            currentScreen?.let { Text(text = it.title) }
        },
        navigationIcon = {
            if (currentScreen != null && currentScreen != Screen.Start) {
                IconButton(onClick = {
                    navController.navigate(Screen.Start.route) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LunchTrayApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val currentScreen = Screen.entries.find { it.route == currentRoute }
    val viewModel: OrderViewModel = viewModel()

    Scaffold(
        topBar = {
            LunchTrayAppBar(navController = navController, currentScreen = currentScreen)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Start.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Start.route) {
                StartOrderScreen(
                    onStartOrderButtonClicked = { navController.navigate(Screen.EntreeMenu.route) }
                )
            }
            composable(Screen.EntreeMenu.route) {
                EntreeMenuScreen(
                    options = DataSource.entreeMenuItems,
                    onCancelButtonClicked = { navController.navigate(Screen.Start.route) { popUpTo(0) } },
                    onNextButtonClicked = { navController.navigate(Screen.SideDishMenu.route) },
                    onSelectionChanged = { viewModel.updateEntree(it) }
                )
            }
            composable(Screen.SideDishMenu.route) {
                SideDishMenuScreen(
                    options = DataSource.sideDishMenuItems,
                    onCancelButtonClicked = { navController.navigate(Screen.Start.route) { popUpTo(0) } },
                    onNextButtonClicked = { navController.navigate(Screen.AccompanimentMenu.route) },
                    onSelectionChanged = { viewModel.updateSideDish(it) }
                )
            }
            composable(Screen.AccompanimentMenu.route) {
                AccompanimentMenuScreen(
                    options = DataSource.accompanimentMenuItems,
                    onCancelButtonClicked = { navController.navigate(Screen.Start.route) { popUpTo(0) } },
                    onNextButtonClicked = { navController.navigate(Screen.Checkout.route) },
                    onSelectionChanged = { viewModel.updateAccompaniment(it) }
                )
            }
            composable(Screen.Checkout.route) {
                val uiState by viewModel.uiState.collectAsState()
                CheckoutScreen(
                    orderUiState = uiState,
                    onCancelButtonClicked = { navController.navigate(Screen.Start.route) { popUpTo(0) } },
                    onNextButtonClicked = { navController.navigate(Screen.Start.route) { popUpTo(0) } }
                )
            }
        }
    }
}