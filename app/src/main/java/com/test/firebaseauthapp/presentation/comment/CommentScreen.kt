package com.test.firebaseauthapp.presentation.comment

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.test.firebaseauthapp.core.LoadingBox
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.presentation.comment.components.CommentItem

@Composable
fun CommentScreen(
    viewModel: CommentViewModel = koinViewModel(),
    postId: String,
) {
    LaunchedEffect(Unit) {
        viewModel.setPostId(postId)
        viewModel.fetchComments()
    }

    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            reverseLayout = true
        ) {
            when (val response = state.comments) {
                is NetworkResponse.Failure -> {
                    item {
                        Text(
                            text = response.error,
                            color = Color.Red,
                            fontSize = 16.sp
                        )
                    }
                    Log.d("cvv", "CommentScreen:${response.error} ")
                }

                NetworkResponse.Idle -> {}

                NetworkResponse.Loading -> {
                    item {
                        LoadingBox()
                    }
                }

                is NetworkResponse.Success -> {
                    items(response.data) { comment ->
                        CommentItem(
                            comment = comment,
                            onDelete = {
                                viewModel.deleteComment(
                                    commentId = comment.id,
                                    postId = postId
                                )
                            },
                            onEdit = { updatedComment ->
                                viewModel.updateComment(
                                    commentId = comment.id,
                                    comment = updatedComment,
                                    postId = postId
                                )
                            }
                        )
                    }
                }
            }
        }

        Column(modifier = Modifier.padding(12.dp)) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.comment,
                onValueChange = { viewModel.setComment(it) },
                placeholder = { Text("Write a comment...") }
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                modifier = Modifier.align(Alignment.End),
                onClick = {
                    viewModel.addComment()
                }
            ) {
                Text("Post")
            }
        }
    }
}


