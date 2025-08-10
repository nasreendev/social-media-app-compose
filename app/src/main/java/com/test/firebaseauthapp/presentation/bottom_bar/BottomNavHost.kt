package com.test.firebaseauthapp.presentation.bottom_bar

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.test.firebaseauthapp.presentation.home.HomeScreen
import com.test.firebaseauthapp.presentation.profile.ProfileScreen

@Composable
fun BottomNavHost(
    selectedItem: Int,
    modifier: Modifier = Modifier,
    popBackStack: () -> Unit,
    navToUsers: () -> Unit,
    navToAddPost: () -> Unit,
    navToComment: (String) -> Unit,
) {

    when (selectedItem) {
        0 -> HomeScreen(
            popBackStack = {
                popBackStack.invoke()
            },
            navToUsers = {
                navToUsers.invoke()
            },
            modifier = modifier,
            navToComment = {
                navToComment.invoke(it).toString()
            }
        )

        1 -> ProfileScreen(
            navToAddPost = {
                navToAddPost.invoke()
            }
        )
    }
}