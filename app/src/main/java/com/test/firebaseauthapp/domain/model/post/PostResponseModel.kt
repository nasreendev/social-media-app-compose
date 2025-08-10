package com.test.firebaseauthapp.domain.model.post

import kotlinx.serialization.Serializable

@Serializable
data class PostResponseModel(
    val data: List<PostModel>,
    val error: String? = null,
    val isSuccess: Boolean,
    val message: String,
)