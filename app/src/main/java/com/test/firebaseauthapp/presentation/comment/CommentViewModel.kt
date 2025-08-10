package com.test.firebaseauthapp.presentation.comment

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.data.prefs.MyPrefs
import com.test.firebaseauthapp.domain.model.comment.CommentModel
import com.test.firebaseauthapp.domain.repository.CommentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CommentState(
    val postId: String = "",
    val comment: String = "",
    val comments: NetworkResponse<List<CommentModel>> = NetworkResponse.Idle,
)

class CommentViewModel(
    private val repository: CommentRepository,
    private val prefs: MyPrefs,
) : ViewModel() {

    private val _state = MutableStateFlow(CommentState())
    val state = _state.asStateFlow()


    fun setPostId(postId: String) {
        _state.update {
            it.copy(
                postId = postId
            )
        }
    }

    fun fetchComments() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    comments = NetworkResponse.Idle
                )
            }
            val comments = repository.getCommentsOfPost(
                postId = _state.value.postId
            )
            _state.update {
                it.copy(
                    comments = comments
                )
            }
        }
    }

    fun addComment() {
        viewModelScope.launch {
            repository.addComment(
                postId = _state.value.postId,
                comment = _state.value.comment,
                token = prefs.token
            )
        }
    }

    fun updateComment(
        commentId: String,
        postId: String,
        comment: String,
    ) {
        viewModelScope.launch {
            repository.updateComment(
                token = prefs.token,
                commentId = commentId,
                comment = comment,
                postId =postId
            )
        }
    }

    fun deleteComment(
        commentId: String,
        postId: String
    ) {
        viewModelScope.launch {
            repository.deleteComment(
                token = prefs.token,
                commentId = commentId,
                postId=postId
            )
        }
    }

    fun setComment(comment: String) {
        _state.update {
            it.copy(
                comment = comment
            )
        }
    }
}