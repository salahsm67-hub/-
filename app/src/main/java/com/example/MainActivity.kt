package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.SoodsanjTheme
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.AppScreen
import com.example.viewmodel.SoodsanjViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val viewModel: SoodsanjViewModel = viewModel()
                val currentScreen by viewModel.currentScreen.collectAsState()

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = SoodsanjTheme.DeepObsidian
                ) {
                    when (currentScreen) {
                        AppScreen.SPLASH -> SplashScreen(viewModel)
                        AppScreen.ONBOARDING -> OnboardingScreen(viewModel)
                        AppScreen.DASHBOARD -> DashboardScreen(viewModel)
                        AppScreen.ADD_ASSET -> DashboardScreen(viewModel) // Handled dynamically in Dialogs inside Dashboard
                        AppScreen.REPORTS -> ReportsScreen(viewModel)
                        AppScreen.VIRAL_TOOLS -> ViralToolsScreen(viewModel)
                        AppScreen.PM_VISION_ADVISOR -> AdvisorRoadmapScreen(viewModel)
                        AppScreen.SETTINGS -> SettingsScreen(viewModel)
                    }
                }
            }
        }
    }
}
