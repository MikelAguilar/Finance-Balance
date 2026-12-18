package com.miguelaguilar.financebalance.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.miguelaguilar.financebalance.screens.login.LoginScreen
import com.miguelaguilar.financebalance.screens.onboarding.OnboardingMain
import com.miguelaguilar.financebalance.screens.onboarding.OnboardingOne
import com.miguelaguilar.financebalance.screens.onboarding.OnboardingThree
import com.miguelaguilar.financebalance.screens.onboarding.OnboardingTwo
import com.miguelaguilar.financebalance.screens.register.RegisterScreen
import com.miguelaguilar.financebalance.screens.splash.SplashScreen

@Composable
fun NavigationWrapper(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Splash, modifier = modifier) {
        composable<Splash> {
            SplashScreen(
                onNext = {
                    navController.navigate(Onboarding) {
                        popUpTo<Splash> { inclusive = true }
                    }
                }
            )
        }
        
        composable<Onboarding> {
            // onFinish vacío hasta que exista Iniciar sesión.
            OnboardingMain(pages = listOf({ OnboardingOne() }, { OnboardingTwo() }, { OnboardingThree() }), onFinish = {
                navController.navigate(Login)
            })
        }
        
        composable<Login> {
            LoginScreen(){}
        }
        
        composable<Register> {
            RegisterScreen(onRegister = { navController.navigate(Login)}, onLoginClicked = { navController.navigate(Login)})
        }
    }
}
