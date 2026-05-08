package com.edard.localserviceproviders.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.edard.localserviceproviders.ui.screens.auth.LoginScreen
import com.edard.localserviceproviders.ui.screens.auth.SignupScreen
import com.edard.localserviceproviders.ui.screens.home.Home1
import com.edard.localserviceproviders.ui.screens.home.HomeScreen
import com.edard.localserviceproviders.ui.screens.profile.ProfileScreen
import com.edard.localserviceproviders.ui.screens.scaffold.ScaffoldScreen
import com.edard.localserviceproviders.ui.screens.serviceproviders.CarWasherScreen
import com.edard.localserviceproviders.ui.screens.serviceproviders.CarpenterScreen
import com.edard.localserviceproviders.ui.screens.serviceproviders.ElectricianScreen
import com.edard.localserviceproviders.ui.screens.serviceproviders.MasonScreen
import com.edard.localserviceproviders.ui.screens.serviceproviders.MechanicScreen
import com.edard.localserviceproviders.ui.screens.serviceproviders.PainterScreen
import com.edard.localserviceproviders.ui.screens.serviceproviders.PhoneRepairScreen
import com.edard.localserviceproviders.ui.screens.serviceproviders.PlumberScreen
import com.edard.localserviceproviders.ui.screens.splash.SplashScreen
import com.edard.localserviceproviders.ui.screens.upload.UploadFormScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }

        composable(ROUTE_SIGNUP) {
            SignupScreen(navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }
        composable(ROUTE_HOME) {
            HomeScreen(navController)
        }
        composable(ROUTE_UPLOAD) {
            UploadFormScreen(navController)
        }
        composable(ROUTE_PROFILE) {
            ProfileScreen(navController)
        }
        composable(ROUTE_SCAFFOLD) {
            ScaffoldScreen(navController)
        }
        composable(ROUTE_HOME1) {
            Home1(navController)
        }
        composable(ROUTE_PLUMBER) {
            PlumberScreen(navController)
        }
        composable(ROUTE_CARPENTER) {
            CarpenterScreen(navController)
        }
        composable(ROUTE_CARWASHER) {
            CarWasherScreen(navController)
        }
        composable(ROUTE_ELECTRICIAN) {
            ElectricianScreen(navController)
        }
        composable(ROUTE_MASON) {
            MasonScreen(navController)
        }
        composable(ROUTE_MECHANIC) {
            MechanicScreen(navController)
        }
        composable(ROUTE_PAINTER) {
            PainterScreen(navController)
        }
        composable(ROUTE_PHONEREPAIR) {
            PhoneRepairScreen(navController)
        }


    }
}