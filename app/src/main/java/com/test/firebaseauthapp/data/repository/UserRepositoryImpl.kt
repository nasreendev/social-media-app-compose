package com.test.firebaseauthapp.data.repository

import com.test.firebaseauthapp.data.network.AuthApi
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.domain.model.user.UserModel
import com.test.firebaseauthapp.domain.repository.UserRepository

class UserRepositoryImpl(
    private val api: AuthApi,
) : UserRepository {
    override suspend fun getUsers(token: String): NetworkResponse<List<UserModel>> {
        return api.getAllUsers(token)
    }

    override suspend fun getLoggedInUser(token: String): NetworkResponse<UserModel> {
        return api.getLoggedInUser(token)
    }
}