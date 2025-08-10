package com.test.firebaseauthapp.presentation.bottom_bar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

enum class BottomNavItems(
    val title: String,
    val icon: ImageVector,
) {
    Home("Home", Icons.Default.Home),
    Profile("Profile", Icons.Default.Person)
}