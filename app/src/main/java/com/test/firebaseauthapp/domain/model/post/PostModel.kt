package com.test.firebaseauthapp.domain.model.post

import kotlinx.serialization.Serializable

@Serializable
data class PostModel(
    val id: String,
    val content: String,
    val username: String,
    val createdAt: String,
)