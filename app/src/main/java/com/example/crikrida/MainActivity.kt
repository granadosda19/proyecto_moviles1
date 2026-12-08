package com.example.crikrida

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.crikrida.ui.screens.CustomerRoute
import com.example.crikrida.ui.screens.LoginRoute
import com.example.crikrida.ui.theme.CriKriDaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        val appContainer = (application as CriKriDaApplication).appContainer
        setContent {
            CriKriDaTheme {
                var isLoggedIn by rememberSaveable { mutableStateOf(false) }

                if (isLoggedIn) {
                    CustomerRoute(
                        customerRepository = appContainer.customerRepository,
                        onLogoutClick = { isLoggedIn = false }
                    )
                } else {
                    LoginRoute(
                        userRepository = appContainer.userRepository,
                        onLoginSuccess = { isLoggedIn = true }
                    )
                }
            }
        }
    }
}
