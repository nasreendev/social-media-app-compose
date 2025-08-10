package com.test.firebaseauthapp.domain.model.user

import kotlinx.serialization.Serializable

@Serializable
data class SingleUserResponseModel(
    val data: UserModel,
    val error: String? = null,
    val isSuccess: Boolean,
    val message: String
)
