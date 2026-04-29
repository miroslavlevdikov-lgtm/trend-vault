package com.app.mshekari

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.app.mshekari.navigation.Main
import com.app.mshekari.navigation.Onboarding
import com.app.mshekari.navigation.Splash
import com.app.mshekari.ui.screens.main.MainScreen
import com.app.mshekari.ui.theme.MSHEKARITheme

class TRVTMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MSHEKARITheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val rootNavController = rememberNavController()

                    NavHost(navController = rootNavController, startDestination = Splash) {
                        composable<Splash> {
                            val splashViewModel:
                                    com.app.mshekari.ui.screens.splash.TRVTSplashViewModel =
                                org.koin.androidx.compose.koinViewModel()
                            val onboardingCompleted by
                            splashViewModel.onboardingCompleted.collectAsState()

                            com.app.mshekari.ui.screens.splash.SplashScreen(
                                onNavigateToOnboarding = {
                                    rootNavController.navigate(Onboarding) {
                                        popUpTo(Splash) { inclusive = true }
                                    }
                                },
                                onNavigateToMain = {
                                    rootNavController.navigate(Main) {
                                        popUpTo(Splash) { inclusive = true }
                                    }
                                },
                                onboardingCompleted = onboardingCompleted
                            )
                        }
                        composable<Onboarding> {
                            com.app.mshekari.ui.screens.onboarding.OnboardingScreen(
                                onFinish = {
                                    rootNavController.navigate(Main) {
                                        popUpTo(Onboarding) { inclusive = true }
                                    }
                                }
                            )
                        }
                        composable<Main> { MainScreen() }
                    }
                }
            }
        }
    }
}
