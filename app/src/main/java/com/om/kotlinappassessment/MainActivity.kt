package com.om.kotlinappassessment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.om.kotlinappassessment.navigation.AppNavHost
import com.om.kotlinappassessment.ui.theme.KotlinAppAssessmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            KotlinAppAssessmentTheme {
                val navController = rememberNavController()
                AppNavHost()
            }
        }
    }
}
