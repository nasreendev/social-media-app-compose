package com.test.firebaseauthapp.data.model

import kotlinx.serialization.Serializable


@Serializable
data class SignUpRequest(
    val username: String,
    val email: String,
    val password: String,
    val isPublic: Boolean,
)

@Serializable
data class SignUpResponse(
    val isSuccess: Boolean,
    val message: String,
    val error: String? = null,
)


@Serializable
data class SignInRequest(
    val email: String,
    val password: String,
)

@Serializable
data class SignInResponse(
    val isSuccess: Boolean,
    val message: String,
    val token: String,
    val error: String? = null,
)

@Serializable
data class CommentRequest(
    val postId: String,
    val comment: String,
)

@Serializable
data class PostRequest(
    val content: String,
)

@Serializable
data class CommentsRequest(
    val comment: String,
)
