package com.test.firebaseauthapp.data.repository

import android.util.Log
import com.test.firebaseauthapp.data.model.SignInResponse
import com.test.firebaseauthapp.data.model.SignUpResponse
import com.test.firebaseauthapp.data.network.AuthApi
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val api: AuthApi,
) : AuthRepository {
    override suspend fun signUp(
        username: String,
        email: String,
        password: String,
        isPublic: Boolean
    ): NetworkResponse<SignUpResponse> {
        return api.signUp(
            username = username,
            email = email,
            password = password,
            isPublic = isPublic
        )
        Log.d("cvv", "Username:$username ")
        Log.d("cvv", "Email:$email ")
        Log.d("cvv", "Password:$password ")
        Log.d("cvv", "isPublic:$isPublic ")
    }

    override suspend fun signIn(
        email: String,
        password: String,
    ): NetworkResponse<SignInResponse> {
        return api.signIn(
            email = email,
            password = password
        )
    }
}