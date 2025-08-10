package com.test.firebaseauthapp.presentation.user

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.test.firebaseauthapp.core.LoadingBox
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.presentation.user.components.UserCard
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreen(
    viewModel: UserViewModel = koinViewModel(),
    modifier: Modifier = Modifier,
    popBackStack: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Users")
                },
                navigationIcon = {
                    Image(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "chat",
                        modifier = Modifier
                            .padding(start = 10.dp, end = 10.dp)
                            .clip(CircleShape)
                            .clickable {
                                popBackStack.invoke()
                            },
                        contentScale = ContentScale.Crop,
                    )
                }
            )
        },
        modifier = modifier
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            when (val response = state.users) {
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
                    items(response.data) {model->
                        UserCard(model)
                    }
                }
            }
        }
    }
}