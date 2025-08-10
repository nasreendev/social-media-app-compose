package com.test.firebaseauthapp.domain.repository

import com.test.firebaseauthapp.data.model.SignInResponse
import com.test.firebaseauthapp.data.model.SignUpResponse
import com.test.firebaseauthapp.data.network.NetworkResponse

interface AuthRepository {
    suspend fun signUp(
        username: String,
        email: String,
        password: String,
        isPublic: Boolean
    ): NetworkResponse<SignUpResponse>

    suspend fun signIn(
        email: String,
        password: String,
    ): NetworkResponse<SignInResponse>

}