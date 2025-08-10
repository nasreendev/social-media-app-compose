package com.test.firebaseauthapp.domain.model.comment

import kotlinx.serialization.Serializable

@Serializable
data class CommentResponseModel(
    val data: List<CommentModel>,
    val error: String? = null,
    val isSuccess: Boolean,
    val message: String,
)
