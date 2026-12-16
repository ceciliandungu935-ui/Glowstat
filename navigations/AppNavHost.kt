package com.beauty.glowstat.screens.navigations

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.beauty.glowstat.screens.Homescreen
import com.beauty.glowstat.screens.OnBoarding1Screen
import com.beauty.glowstat.screens.OnBoarding2Screen
import com.beauty.glowstat.screens.OnBoarding3Screen
import com.beauty.glowstat.screens.auth.LoginScreen
import com.beauty.glowstat.screens.auth.RegisterScreen
import com.beauty.glowstat.screens.intent.IntentScreen
import com.beauty.glowstat.screens.order.OrderUploadScreen
import com.beauty.glowstat.screens.order.ViewOrdersScreen
import com.beauty.glowstat.screens.scaffold.ScaffoldScreen
import com.beauty.glowstat.screens.splash.SplashScreenScreen
import com.beauty.glowstat.screens.BookingScreen
import com.beauty.glowstat.screens.PaymentsScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_ONBOARDING1
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUT_HOME) {
            Homescreen(navController)
        }

        composable(ROUT_LOGIN) {
            LoginScreen(navController)
        }

        composable(ROUT_REGISTER) {
            RegisterScreen(navController)
        }

        composable(ROUT_ONBOARDING1) {
            OnBoarding1Screen(navController)
        }


        composable(ROUT_INTENT) {
            IntentScreen(navController)
        }

        composable(ROUT_SPLASHSCREEN) {
            SplashScreenScreen(navController)
        }

        composable(ROUT_SCAFFOLDSCREEN) {
            ScaffoldScreen(navController)
        }

        composable(ROUT_BOOKINGSCREEN) {
            BookingScreen(navController)
        }

        composable(ROUT_PAYMENTSSCREEN) {
            val previousEntry = navController.previousBackStackEntry

            val date = previousEntry
                ?.savedStateHandle
                ?.get<String>("appointmentDate") ?: ""

            val time = previousEntry
                ?.savedStateHandle
                ?.get<String>("appointmentTime") ?: ""

            val service = previousEntry
                ?.savedStateHandle
                ?.get<String>("appointmentService") ?: ""

            val price = previousEntry
                ?.savedStateHandle
                ?.get<Int>("appointmentPrice") ?: 0

            PaymentsScreen(
                navController = navController,
                service = service,
                date = date,
                time = time,
                price = price
            )
        }
    }
}
