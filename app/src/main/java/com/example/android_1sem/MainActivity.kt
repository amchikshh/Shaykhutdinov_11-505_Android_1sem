package com.example.android_1sem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.android_1sem.GameListScreen
import com.example.android_1sem.OnboardingBottomSheet
import com.example.android_1sem.ui.theme.Android_1semTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Android_1semTheme {
                val context = LocalContext.current
                val preferencesManager = remember { PreferencesManager(context) }
                var onboardingCompleted by remember { mutableStateOf(preferencesManager.isOnboardingCompleted()) }
                var onboardingPage by remember { mutableIntStateOf(0) }
                Surface {
                    GameListScreen()
                    if (!onboardingCompleted) {
                        OnboardingBottomSheet(
                            page = onboardingPage,
                            onBack = {
                                if (onboardingPage > 0) {
                                    onboardingPage--
                                }
                            },
                            onNext = {
                                if (onboardingPage < 4) {
                                    onboardingPage++
                                }
                            },
                            onFinish = {
                                preferencesManager.completeOnboarding()
                                onboardingCompleted = true
                            }
                        )
                    }
                }
            }
        )
    }
}