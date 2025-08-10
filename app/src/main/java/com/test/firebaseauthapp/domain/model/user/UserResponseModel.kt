package com.test.firebaseauthapp.domain.model.user

import kotlinx.serialization.Serializable

@Serializable
data class UserResponseModel(
    val data: List<UserModel>,
    val error: String?,
    val isSuccess: Boolean,
    val message: String
)