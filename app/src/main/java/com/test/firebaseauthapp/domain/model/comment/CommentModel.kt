package com.test.firebaseauthapp.domain.model.comment

import kotlinx.serialization.Serializable

@Serializable
data class CommentModel(
    val id: String="",
    val username: String="",
    val uid: String="",
    val pid: String="",
    val comment: String="",
    val createdAt: String="",
)

