package com.test.firebaseauthapp.presentation.home


import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.test.firebaseauthapp.R
import com.test.firebaseauthapp.core.LoadingBox
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.navigation.Routes
import com.test.firebaseauthapp.presentation.home.components.PostItem
import com.test.firebaseauthapp.presentation.user.UserViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
    userViewModel: UserViewModel = koinViewModel(),
    popBackStack: () -> Unit,
    modifier: Modifier = Modifier,
    navToUsers: () -> Unit,
    navToComment:(String)-> String
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Home")
                },
                actions = {
                    Image(
                        painter = painterResource(id = R.drawable.ic_chat),
                        contentDescription = "chat",
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clip(CircleShape)
                            .clickable {
                                navToUsers.invoke()
                            },
                        contentScale = ContentScale.Crop,
                    )
                    Image(
                        painter = painterResource(id = R.drawable.ic_logout),
                        contentDescription = "Logout",
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clip(CircleShape)
                            .clickable {
                                userViewModel.signOut()
                                popBackStack.invoke()
                            },
                        contentScale = ContentScale.Crop,
                    )
                },
            )
        },
        modifier = modifier
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            when (val response = state.posts) {
                is NetworkResponse.Failure -> {
                    item {
                        Text(text = "${response.error}")
                        Log.d("cvv", "HomeScreen:${response.error} ")
                    }
                }

                NetworkResponse.Idle -> {

                }

                NetworkResponse.Loading -> {
                    item {
                        LoadingBox()
                    }
                }

                is NetworkResponse.Success -> {
                    items(response.data) { model ->
                        PostItem(
                            post = model,
                            navToComment = {postId->
                            navToComment.invoke(postId)
                        })
                        Log.d("cvv", "HomeScreen:${state.posts} ")
                    }
                }
            }
        }
    }
}
