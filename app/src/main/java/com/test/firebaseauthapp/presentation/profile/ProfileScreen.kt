package com.test.firebaseauthapp.presentation.profile

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.presentation.home.components.PostItem


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = koinViewModel(),
    navToAddPost: () -> Unit,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    when (val response = state.user) {
        is NetworkResponse.Failure -> {
            Text(
                text = response.error,
                color = Color.Red,
                fontSize = 16.sp
            )
            Log.d("cvv", "ProfileScreen:${response.error} ")
        }

        is NetworkResponse.Success -> {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(response.data.username)
                        },
                    )
                },
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = {
                            navToAddPost.invoke()
                        },
                        modifier = Modifier.padding(bottom = 100.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "",
                        )
                    }
                }
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(it)
                ) {
                    when (val res = state.posts) {
                        is NetworkResponse.Failure -> {
                            item {
                                Text(
                                    text = res.error,
                                    color = Color.Red,
                                    fontSize = 16.sp
                                )
                            }
                        }

                        is NetworkResponse.Success -> {
                            items(res.data) { post ->
                                PostItem(post = post, navToComment = {
                                })
                            }
                        }

                        else -> {}
                    }
                }
            }
        }

        else -> null
    }
}