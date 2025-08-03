package com.lakshman.tripmate

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lakshman.tripmate.ui.screens.DummyScreen
import com.lakshman.tripmate.ui.screens.OnboardingScreen
import com.lakshman.tripmate.ui.screens.SplashScreen


enum class TripMateScreen(){
    Splash,
    Onboard,
    Home,
    Dummy,
    Login
}
@Composable
fun TripMateApp(modifier: Modifier = Modifier){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination =TripMateScreen.Splash.name ,
        modifier = modifier,
    ){
        composable(TripMateScreen.Splash.name){
            SplashScreen(onSplashEnd = {
                navController.navigate(TripMateScreen.Onboard.name){
                    popUpTo(TripMateScreen.Splash.name){inclusive = true}
                }
            })
        }
        composable(TripMateScreen.Onboard.name) {
            val context = LocalContext.current
            OnboardingScreen(
                onLocationGranted = {
                    navController.navigate(TripMateScreen.Login.name) {
                        popUpTo(TripMateScreen.Onboard.name) { inclusive = true }
                    }
                },
                onExit = {
                    // Exit the app
                    (context as? android.app.Activity)?.finish()
                }
            )
        }
        composable (TripMateScreen.Login.name){
            DummyScreen()
        }
        composable(TripMateScreen.Home.name){

        }
        composable(TripMateScreen.Dummy.name){
            DummyScreen()
        }
    }

}