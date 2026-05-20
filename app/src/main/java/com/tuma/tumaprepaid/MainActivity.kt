package com.tuma.tumaprepaid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tuma.tumaprepaid.presentation.screens.*
import com.tuma.tumaprepaid.presentation.viewmodel.DashboardViewModel
import com.tuma.tumaprepaid.ui.theme.TumaPrepaidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TumaPrepaidTheme {
                TumaApp()
            }
        }
    }
}

@Composable
fun TumaApp() {
    val navController = rememberNavController()
    val dashboardViewModel: DashboardViewModel = viewModel()

    NavHost(navController = navController, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(onGetStartedClick = {
                navController.navigate("dashboard")
            })
        }
        composable("dashboard") {
            DashboardScreen(
                viewModel = dashboardViewModel,
                onAddCardClick = { navController.navigate("add_card") },
                onLoadCardClick = { navController.navigate("top_up") },
                onSeeAllActivityClick = { navController.navigate("history") }
            )
        }
        composable("top_up") {
            TopUpScreen(
                onBackClick = { navController.popBackStack() },
                onContinueClick = { _ ->
                    navController.navigate("payment_method")
                }
            )
        }
        composable("add_card") {
            AddCardScreen(
                onBackClick = { navController.popBackStack() },
                onContinueClick = {
                    navController.navigate("validating_card")
                }
            )
        }
        composable("validating_card") {
            ValidatingCardScreen(
                onComplete = {
                    navController.navigate("success/Card Added Successfully/Your card is now available in your Cards Page.")
                }
            )
        }
        composable("payment_method") {
            PaymentMethodScreen(
                onBackClick = { navController.popBackStack() },
                onMethodSelected = { method ->
                    if (method == "M-Pesa") {
                        navController.navigate("add_mpesa")
                    } else {
                        navController.navigate("add_card_funding")
                    }
                }
            )
        }
        composable("add_mpesa") {
            AddMpesaScreen(
                onBackClick = { navController.popBackStack() },
                onLinkClick = {
                    navController.navigate("confirm_mpesa")
                }
            )
        }
        composable("confirm_mpesa") {
            ConfirmMpesaScreen(
                onBackClick = { navController.popBackStack() },
                onConfirmClick = {
                    navController.navigate("success/Card Loaded Successfully/Your funds are now available in your Prepaid Card.")
                }
            )
        }
        composable("add_card_funding") {
            AddCardScreen(
                onBackClick = { navController.popBackStack() },
                onContinueClick = {
                    navController.navigate("validating_card_funding")
                }
            )
        }
        composable("validating_card_funding") {
            ValidatingCardScreen(
                onComplete = {
                    navController.navigate("success/Card Loaded Successfully/Your funds are now available in your Prepaid Card.")
                }
            )
        }
        composable("history") {
            TransactionHistoryScreen(
                viewModel = dashboardViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(
            route = "success/{title}/{message}",
            arguments = listOf(
                navArgument("title") { type = NavType.StringType },
                navArgument("message") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title") ?: "Success"
            val message = backStackEntry.arguments?.getString("message") ?: ""
            SuccessScreen(
                title = title,
                message = message,
                onDoneClick = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }
    }
}
