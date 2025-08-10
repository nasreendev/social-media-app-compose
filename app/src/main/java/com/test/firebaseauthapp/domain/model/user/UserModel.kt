package com.test.firebaseauthapp.domain.model.user

import kotlinx.serialization.Serializable

@Serializable
data class UserModel(
    val id: String,
    val email: String,
    val username: String,
    val createdAt: String
)
