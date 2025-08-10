package com.test.firebaseauthapp.data.repository

import com.test.firebaseauthapp.data.network.AuthApi
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.domain.model.comment.CommentModel
import com.test.firebaseauthapp.domain.repository.CommentRepository

class CommentRepositoryImpl(
    private val api: AuthApi,
) : CommentRepository {
    override suspend fun addComment(
        postId: String,
        comment: String,
        token: String,
    ): NetworkResponse<CommentModel> {
        return api.addComment(
            postId = postId,
            comment = comment,
            token = token
        )
    }

    override suspend fun getCommentsOfPost(
        postId: String,
    ): NetworkResponse<List<CommentModel>> {
        return api.getCommentsOfPost(postId)
    }

    override suspend fun deleteComment(
        token: String,
        commentId: String,
        postId: String
    ): NetworkResponse<CommentModel> {
        return api.deleteComment(
            token = token,
            commentId = commentId
        )
    }

    override suspend fun updateComment(
        token: String,
        commentId: String,
        comment: String,
        postId: String,
    ): NetworkResponse<CommentModel> {
        return api.updateComment(
            token = token,
            commentId = commentId,
            comment = comment
        )
    }
}