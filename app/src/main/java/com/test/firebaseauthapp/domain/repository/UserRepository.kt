package com.test.firebaseauthapp.domain.repository

import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.domain.model.user.UserModel

interface UserRepository {
    suspend fun getUsers(token: String): NetworkResponse<List<UserModel>>
    suspend fun getLoggedInUser(token: String): NetworkResponse<UserModel>
}