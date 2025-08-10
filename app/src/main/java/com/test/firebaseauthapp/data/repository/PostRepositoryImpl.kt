package com.test.firebaseauthapp.data.repository

import com.test.firebaseauthapp.data.network.AuthApi
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.domain.model.post.PostModel
import com.test.firebaseauthapp.domain.repository.PostRepository

class PostRepositoryImpl(
    private val api: AuthApi,
) : PostRepository {
    override suspend fun getLoggedInUsersPost(
        token: String,
    ): NetworkResponse<List<PostModel>> {
        return api.getLoggedInUsersPost(token)
    }

    override suspend fun createPost(
        content: String,
        token: String,
    ): NetworkResponse<PostModel> {
        return api.createPost(
            content = content,
            token = token
        )
    }

    override suspend fun getAllPosts(token: String): NetworkResponse<List<PostModel>> {
        return api.getAllPosts(token)
    }
}