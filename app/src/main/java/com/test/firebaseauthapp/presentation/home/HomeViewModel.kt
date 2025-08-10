package com.test.firebaseauthapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.data.prefs.MyPrefs
import com.test.firebaseauthapp.domain.model.post.PostModel
import com.test.firebaseauthapp.domain.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeState(
    val posts: NetworkResponse<List<PostModel>> = NetworkResponse.Idle,
)

class HomeViewModel(
    private val repository: PostRepository,
    private val prefs: MyPrefs,
) : ViewModel() {


    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    init {
        fetchPosts()
    }

    fun fetchPosts() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    posts = NetworkResponse.Loading
                )
            }
            val posts = repository.getAllPosts(
                token = prefs.token
            )
            _state.update {
                it.copy(
                    posts = posts
                )
            }
        }
    }
}