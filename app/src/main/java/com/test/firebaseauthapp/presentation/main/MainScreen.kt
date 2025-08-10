package com.test.firebaseauthapp.presentation.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.test.firebaseauthapp.presentation.bottom_bar.BottomNavHost
import com.test.firebaseauthapp.presentation.bottom_bar.BottomNavItems
import com.test.firebaseauthapp.ui.theme.LightBlue
import com.test.firebaseauthapp.ui.theme.MainColor

@Composable
fun MainScreen(
    popBackStack: () -> Unit,
    navToUsers: () -> Unit,
    navToAddPost: () -> Unit,
    navToComment: (String) -> Unit
    ) {

    var selectedItem by remember {
        mutableIntStateOf(0)
    }
    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                BottomNavItems.entries.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedItem == index,
                        onClick = {
                            selectedItem = index
                        },
                        label = {
                            Text(
                                text = item.title,
                                color = if (selectedItem == index) Color(0xFF3F51B5) else Color(
                                    0xFF9FA8DA
                                )
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = "",
                                tint = if (selectedItem == index) Color(0xFF3F51B5) else Color(
                                    0xFF9FA8DA
                                )
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) {
        BottomNavHost(
            modifier = Modifier.padding(it),
            selectedItem = selectedItem,
            popBackStack = {
                popBackStack.invoke()
            },
            navToUsers = {
                navToUsers.invoke()
            },
            navToAddPost = {
                navToAddPost.invoke()
            },
            navToComment = {
                navToComment.invoke(it)
            }
        )
    }
}