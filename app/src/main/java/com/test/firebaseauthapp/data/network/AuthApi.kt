package com.test.firebaseauthapp.data.network

import com.test.firebaseauthapp.data.model.CommentRequest
import com.test.firebaseauthapp.data.model.CommentsRequest
import com.test.firebaseauthapp.data.model.PostRequest
import com.test.firebaseauthapp.data.model.SignInRequest
import com.test.firebaseauthapp.data.model.SignInResponse
import com.test.firebaseauthapp.data.model.SignUpRequest
import com.test.firebaseauthapp.data.model.SignUpResponse
import com.test.firebaseauthapp.domain.model.comment.CommentModel
import com.test.firebaseauthapp.domain.model.comment.CommentResponseModel
import com.test.firebaseauthapp.domain.model.post.PostModel
import com.test.firebaseauthapp.domain.model.post.PostResponseModel
import com.test.firebaseauthapp.domain.model.user.SingleUserResponseModel
import com.test.firebaseauthapp.domain.model.user.UserModel
import com.test.firebaseauthapp.domain.model.user.UserResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.http.parameters


class AuthApi(private val client: HttpClient) {
    private val BASE_URL = "https://564wlzsw-8000.inc1.devtunnels.ms/"
    suspend fun signUp(
        username: String,
        email: String,
        password: String,
        isPublic: Boolean,
    ): NetworkResponse<SignUpResponse> {
        return try {
            val response = client.post("${BASE_URL}signUp") {
                contentType(ContentType.Application.Json)
                setBody(
                    SignUpRequest(
                        username = username,
                        email = email,
                        password = password,
                        isPublic = isPublic
                    )
                )
            }.body<SignUpResponse>()
            NetworkResponse.Success(response)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun signIn(
        email: String,
        password: String,
    ): NetworkResponse<SignInResponse> {
        return try {
            val response = client.post("${BASE_URL}signIn") {
                contentType(ContentType.Application.Json)
                setBody(
                    SignInRequest(
                        email = email,
                        password = password
                    )
                )
            }.body<SignInResponse>()
            NetworkResponse.Success(response)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun getAllUsers(
        token: String,
    ): NetworkResponse<List<UserModel>> {
        return try {
            val response = client.get("${BASE_URL}users") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                contentType(ContentType.Application.Json)
            }.body<UserResponseModel>()
            NetworkResponse.Success(data = response.data)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun getLoggedInUser(
        token: String,
    ): NetworkResponse<UserModel> {
        return try {
            val response = client.get("${BASE_URL}user") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                contentType(ContentType.Application.Json)
            }.body<SingleUserResponseModel>()
            NetworkResponse.Success(response.data)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun getLoggedInUsersPost(
        token: String,
    ): NetworkResponse<List<PostModel>> {
        return try {
            val response = client.get("${BASE_URL}posts") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                contentType(ContentType.Application.Json)
            }.body<PostResponseModel>()
            NetworkResponse.Success(response.data)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun createPost(
        content: String,
        token: String,
    ): NetworkResponse<PostModel> {
        return try {
            val response = client.post("${BASE_URL}post") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer ${token}")
                }
                setBody(
                    PostRequest(
                        content = content
                    )
                )
                contentType(ContentType.Application.Json)
            }.body<PostModel>()
            NetworkResponse.Success(response)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun getAllPosts(
        token: String,
    ): NetworkResponse<List<PostModel>> {
        return try {
            val response = client.get("${BASE_URL}allPosts") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                contentType(ContentType.Application.Json)
            }.body<PostResponseModel>()
            NetworkResponse.Success(response.data)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun addComment(
        postId: String,
        comment: String,
        token: String,
    ): NetworkResponse<CommentModel> {
        return try {
            val response = client.post("${BASE_URL}comment") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                setBody(
                    CommentRequest(
                        postId = postId,
                        comment = comment
                    )
                )
                contentType(ContentType.Application.Json)
            }.body<CommentModel>()
            NetworkResponse.Success(response)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun getCommentsOfPost(
        postId: String,
    ): NetworkResponse<List<CommentModel>> {
        return try {
            val response = client.get("${BASE_URL}comments") {
                url {
                    parameters.append("postId", postId)
                }
                contentType(ContentType.Application.Json)
            }.body<CommentResponseModel>()
            NetworkResponse.Success(response.data)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun deleteComment(
        token: String,
        commentId: String,
    ): NetworkResponse<CommentModel> {
        return try {
            val response = client.delete("${BASE_URL}comment/$commentId") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
            }.body<CommentModel>()
            NetworkResponse.Success(response)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }

    suspend fun updateComment(
        token: String,
        comment: String,
        commentId: String,
    ): NetworkResponse<CommentModel> {
        return try {
            val response = client.put("${BASE_URL}comment/$commentId") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                setBody(
                    CommentsRequest(
                        comment = comment,
                    )
                )
                contentType(ContentType.Application.Json)
            }.body<CommentModel>()
            NetworkResponse.Success(response)
        } catch (e: Exception) {
            NetworkResponse.Failure(e.localizedMessage ?: "")
        }
    }
}