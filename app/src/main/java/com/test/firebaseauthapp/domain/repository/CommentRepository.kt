package com.test.firebaseauthapp.domain.repository

import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.domain.model.comment.CommentModel

interface CommentRepository {
    suspend fun addComment(
        postId: String,
        comment: String,
        token: String,
    ): NetworkResponse<CommentModel>

    suspend fun getCommentsOfPost(
        postId: String,
    ): NetworkResponse<List<CommentModel>>
    suspend fun deleteComment(
        token: String,
        commentId: String,
        postId: String
    ): NetworkResponse<CommentModel>

    suspend fun updateComment(
        token: String,
        commentId: String,
        comment: String,
        postId: String
    ): NetworkResponse<CommentModel>
}