package com.example.maingametime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.maingametime.presentation.combatinfo.CombatInfoScreen
import com.example.maingametime.presentation.discovercombats.DiscoverScreen
import com.example.maingametime.presentation.landing.LandingScreen
import com.example.maingametime.presentation.onboard.OnBoardScreen
import com.example.maingametime.presentation.onboard.OnBoardingPage
import com.example.maingametime.presentation.onboard.OnBoardingPages
import com.example.maingametime.presentation.schedule.ScheduleScreen
import com.example.maingametime.presentation.signin.SignInScreen
import com.example.maingametime.presentation.signup.SignUpScreen
import com.example.maingametime.presentation.splash.SplashScreen
import com.example.maingametime.presentation.ui.theme.MainGameTimeTheme
import com.example.uikit.UiKitCard


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainGameTimeTheme {
                val navController = rememberNavController()

                NavHost(navController, startDestination = Splash) {
                    composable<Splash> {
                        SplashScreen(
                            landingNav = {
                                navController.navigate(Landing) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                }
                            },
                            onBoardNav = {
                                navController.navigate(OnBoard) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                }
                            },
                        )
                    }
                    composable<OnBoard> {
                        OnBoardScreen(
                            pageCount = OnBoardingPages,
                            onNavigate = { navController.navigate(SignUp) }
                        )
                    }
                    composable<SignUp> {
                        SignUpScreen(
                            onSignInTravel = { navController.navigate(SignIn) },
                            onNextTravel = {
                                navController.navigate(Landing) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                }
                            },
                        )
                    }
                    composable<SignIn> {
                        SignInScreen(
                            onSignUpTravel = { navController.navigate(SignUp) },
                            onNextTravel = {
                                navController.navigate(Landing) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                    composable<Landing> {
                        LandingScreen(
                            onStatisticsClick = {},
                            onDiscoverClick = { navController.navigate(Discover) },
                            onFabClick = { navController.navigate(Schedule) },
                            onChatClick = {},
                            onProfileClick = {},
                            onLogOutNav = {
                                navController.navigate(SignIn) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                }
                            },
                            onLanguageClick = {},
                            onSkinChangeClick = {}
                        )
                    }
                    composable<Schedule> {
                        ScheduleScreen(
                            onCloseClick = {
                                navController.navigate(Landing) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                }
                            },
                            onStatisticsClick = {},
                            backClick = {navController.popBackStack()}
                        )
                    }
                    composable<Discover> {
                        DiscoverScreen(
                            onBackClick = { navController.popBackStack() },
                            onDiscoverClick = {navController.navigate(Discover)},
                            onChatClick = {},
                            onFabClick = {navController.navigate(Schedule)},
                            onProfileClick = {},
                            onStatisticsClick = {},
                            onGameClick = {gameID ->
                                navController.navigate(CombatInfo(gameID = gameID))
                            }
                        )
                    }
                    composable<CombatInfo> {
                        CombatInfoScreen(
                            onBackClick = {navController.popBackStack()}
                        )
                    }
                }
            }
        }
    }
}
