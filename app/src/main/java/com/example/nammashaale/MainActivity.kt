package com.example.nammashaale

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.google.firebase.auth.FirebaseAuth
import com.example.nammashaale.ui.navigation.AppNavigation
import com.example.nammashaale.ui.screens.LoginScreen
import com.example.nammashaale.ui.screens.RegisterScreen
import com.example.nammashaale.ui.screens.SplashScreen
import com.example.nammashaale.ui.theme.NammaShaaleTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            NammaShaaleTheme {

                var showSplash by remember {
                    mutableStateOf(true)
                }

                var isLoggedIn by remember {
                    mutableStateOf(
                        FirebaseAuth.getInstance()
                            .currentUser != null
                    )
                }

                var showRegister by remember {
                    mutableStateOf(false)
                }

                if (showSplash) {

                    SplashScreen(
                        onNavigate = {
                            showSplash = false
                        }
                    )

                } else {

                    if (isLoggedIn) {

                        AppNavigation(

                            onLogout = {

                                isLoggedIn = false
                            }
                        )

                    } else {

                        if (showRegister) {

                            RegisterScreen(

                                onRegisterSuccess = {
                                    isLoggedIn = true
                                },

                                onLoginClick = {
                                    showRegister = false
                                }
                            )

                        } else {

                            LoginScreen(

                                onLoginSuccess = {
                                    isLoggedIn = true
                                },

                                onRegisterClick = {
                                    showRegister = true
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}