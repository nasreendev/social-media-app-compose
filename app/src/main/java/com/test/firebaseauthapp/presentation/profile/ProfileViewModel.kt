package com.test.firebaseauthapp.presentation.profile

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.data.prefs.MyPrefs
import com.test.firebaseauthapp.domain.model.post.PostModel
import com.test.firebaseauthapp.domain.model.user.UserModel
import com.test.firebaseauthapp.domain.repository.AuthRepository
import com.test.firebaseauthapp.domain.repository.PostRepository
import com.test.firebaseauthapp.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProfileState(
    val user: NetworkResponse<UserModel> = NetworkResponse.Idle,
    val posts: NetworkResponse<List<PostModel>> = NetworkResponse.Idle,
    var content: String = "",
)

class ProfileViewModel(
    private val userRepo: UserRepository,
    private val postRepo: PostRepository,
    private val prefs: MyPrefs,
) : ViewModel() {


    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()

    init {
        getLoggedInUser()
        getLoggedInUsersPost()
    }

    fun setContent(content: String) {
        _state.update {
            it.copy(
                content =content
            )
        }
    }

    fun getLoggedInUser() {
        viewModelScope.launch {
            val user = userRepo.getLoggedInUser(
                token = prefs.token
            )
            _state.update {
                it.copy(
                    user = user
                )
            }
        }
    }

    fun getLoggedInUsersPost() {
        viewModelScope.launch {
            val posts = postRepo.getLoggedInUsersPost(
                token = prefs.token
            )
            _state.update {
                it.copy(
                    posts = posts
                )
            }
        }
    }

    fun addPost() {
        viewModelScope.launch {
         val post=postRepo.createPost(
                content = _state.value.content,
                token = prefs.token
            )
            when(post){
                is NetworkResponse.Failure -> {
                    Log.d("cvv", "addPost:${post.error} ")
                }
                NetworkResponse.Idle -> TODO()
                NetworkResponse.Loading -> TODO()
                is NetworkResponse.Success<*> -> TODO()
            }
        }
    }
}