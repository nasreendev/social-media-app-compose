package com.test.firebaseauthapp.presentation.add_post

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.test.firebaseauthapp.core.VerticalSpace
import com.test.firebaseauthapp.presentation.profile.ProfileViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun AddPostScreen(
    viewModel: ProfileViewModel = koinViewModel(),
    popBackStack: () -> Unit,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        OutlinedTextField(
            value = state.content,
            onValueChange = {
                viewModel.setContent(it)
            },
            label = {
                Text("Content")
            }
        )
        VerticalSpace()
        Button(
            onClick = {
                viewModel.addPost()
                popBackStack.invoke()
            }
        ) {
            Text("Save")
        }
    }
}