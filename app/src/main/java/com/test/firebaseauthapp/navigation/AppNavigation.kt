package com.test.firebaseauthapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.test.firebaseauthapp.presentation.add_post.AddPostScreen
import com.test.firebaseauthapp.presentation.auth.AuthScreen
import com.test.firebaseauthapp.presentation.comment.CommentScreen
import com.test.firebaseauthapp.presentation.home.HomeScreen
import com.test.firebaseauthapp.presentation.main.MainScreen
import com.test.firebaseauthapp.presentation.user.UserListScreen
import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    data object AuthScreen : Routes()

    @Serializable
    data object HomeScreen : Routes()

    @Serializable
    data object MainScreen : Routes()


    @Serializable
    data object UsersScreen : Routes()

    @Serializable
    data object AddPostScreen : Routes()

    @Serializable
    data class CommentScreen(val postId: String) : Routes()
}


@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.AuthScreen
    ) {

        composable<Routes.AuthScreen> {
            AuthScreen(
                navToHome = {
                    navController.navigate(Routes.MainScreen)
                },
            )
        }

        composable<Routes.UsersScreen> {
            UserListScreen(
                popBackStack = {
                    navController.popBackStack()
                }
            )
        }
        composable<Routes.HomeScreen> {
            HomeScreen(
                popBackStack = {
                    navController.popBackStack()
                },
                navToUsers = {
                    navController.navigate(Routes.UsersScreen)
                },
                navToComment = {postId->
                    navController.navigate(Routes.CommentScreen(postId)).toString()
                }
            )
        }
        composable<Routes.CommentScreen>{
            val postId=it.toRoute<Routes.CommentScreen>().postId
            CommentScreen(
                postId = postId
            )
        }
        composable<Routes.AddPostScreen>{
            AddPostScreen(
                popBackStack = {
                    navController.popBackStack()
                }
            )
        }
        composable<Routes.MainScreen> {
            MainScreen(
                popBackStack = {
                    navController.popBackStack()
                },
                navToUsers = {
                    navController.navigate(Routes.UsersScreen)
                },
                navToAddPost = {
                    navController.navigate(Routes.AddPostScreen)
                },
                navToComment = {postId->
                    navController.navigate(Routes.CommentScreen(postId)).toString()
                }
            )
        }
    }
}