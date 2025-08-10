package com.test.firebaseauthapp.domain.repository

import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.domain.model.post.PostModel

interface PostRepository {
    suspend fun getLoggedInUsersPost(
        token: String,
    ): NetworkResponse<List<PostModel>>

    suspend fun createPost(
        content: String,
        token: String,
    ): NetworkResponse<PostModel>

    suspend fun getAllPosts(
        token: String,
    ): NetworkResponse<List<PostModel>>
}