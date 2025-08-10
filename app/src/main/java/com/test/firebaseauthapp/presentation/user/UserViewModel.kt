package com.test.firebaseauthapp.presentation.user

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.data.prefs.MyPrefs
import com.test.firebaseauthapp.domain.model.user.UserModel
import com.test.firebaseauthapp.domain.repository.UserRepository
import com.test.firebaseauthapp.presentation.auth.UiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UserState(
    val users: NetworkResponse<List<UserModel>> = NetworkResponse.Idle,
)

class UserViewModel(
    private val repository: UserRepository,
    private val prefs: MyPrefs,
) : ViewModel() {

    private val _state = MutableStateFlow(UserState())
    val state = _state.asStateFlow()

    private val _event = Channel<UiEvent>()
    val event = _event.receiveAsFlow()

    init {
        fetchUsers()
    }
    private fun fetchUsers() {
        _state.update {
            it.copy(
                users = NetworkResponse.Loading
            )
        }
        viewModelScope.launch {
            val response = repository.getUsers(
                token = prefs.token
            )
            Log.d("cvv", "Token being sent: ${prefs.token}")

            _state.update {
                it.copy(
                    users = response
                )
            }
            when (response) {
                is NetworkResponse.Failure -> {
                    _event.send(UiEvent.ShowToast("Users not loaded"))
                }

                is NetworkResponse.Success -> {
                    _event.send(UiEvent.ShowToast("Users loaded Successfully"))
                }

                else -> null
            }
        }
    }

    fun signOut() {
        prefs.token = ""
    }
}