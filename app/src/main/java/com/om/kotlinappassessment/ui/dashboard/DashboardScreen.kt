package com.om.kotlinappassessment.ui.dashboard

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {

    val menuItems = listOf(
        Triple("Posts", Icons.Default.Article, "posts"),
        Triple("Profile", Icons.Default.Person, ""),
        Triple("Settings", Icons.Default.Settings, "")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text("Hello, Demo User ",
            style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(24.dp))

        menuItems.forEach { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .animateContentSize()
                    .clickable {
                        if (item.third.isNotEmpty())
                            navController.navigate(item.third)
                    },
                elevation = CardDefaults.cardElevation(6.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(item.second, contentDescription = null)
                    Text(item.first, style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}
