package com.test.firebaseauthapp.presentation.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.firebaseauthapp.data.model.SignInResponse
import com.test.firebaseauthapp.data.model.SignUpResponse
import com.test.firebaseauthapp.data.network.NetworkResponse
import com.test.firebaseauthapp.data.prefs.MyPrefs
import com.test.firebaseauthapp.domain.repository.AuthRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


enum class AuthType {
    SIGN_UP,
    SIGN_IN
}

sealed class UiEvent {
    data object NavToHome : UiEvent()
    data class ShowToast(val msg: String) : UiEvent()
}

data class AuthState(
    val authType: AuthType = AuthType.SIGN_UP,
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val signUpResponse: NetworkResponse<SignUpResponse> = NetworkResponse.Idle,
    val signInResponse: NetworkResponse<SignInResponse> = NetworkResponse.Idle,
    val isPublic: Boolean=true
)

class AuthViewModel(
    private val repository: AuthRepository,
    private val prefs: MyPrefs,
) : ViewModel() {

    private val _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    private val _event = Channel<UiEvent>()
    val event = _event.receiveAsFlow()


    fun setAccountVisibility(isPublic: Boolean){
        _state.update {
            it.copy(
                isPublic = isPublic
            )
        }
    }

    fun signUp() {
        _state.update {
            it.copy(
                signUpResponse = NetworkResponse.Loading
            )
        }
        viewModelScope.launch {
            val response = repository.signUp(
                username = _state.value.username,
                email = _state.value.email,
                password = _state.value.password,
                isPublic = _state.value.isPublic
            )

            _state.update {
                it.copy(
                    signUpResponse = response
                )
            }
            when (response) {
                is NetworkResponse.Failure -> {
                    _event.send(UiEvent.ShowToast("Sign up failed"))
                    Log.d("cvv", "signUp:${response.error} ")
                }

                is NetworkResponse.Success -> {
                    _event.send(UiEvent.ShowToast("Sign up success"))
                    switchAuthType()
                    _state.update {
                        it.copy(
                            email = "",
                            password = ""
                        )
                    }
                    _event.send(UiEvent.ShowToast("Please login"))

                }

                else -> null
            }
        }
    }

    fun signIn() {
        _state.update {
            it.copy(
                signInResponse = NetworkResponse.Loading
            )
        }
        viewModelScope.launch {
            val response = repository.signIn(
                email = _state.value.email,
                password = _state.value.password
            )
            _state.update {
                it.copy(
                    signInResponse = response
                )
            }
            when (response) {
                is NetworkResponse.Failure -> {
                    _event.send(UiEvent.ShowToast("Sign in failed"))
                    Log.d("cvv", "signIn: ${response.error}")
                }

                is NetworkResponse.Success -> {
                    _event.send(UiEvent.ShowToast("Sign in success"))
                    prefs.token = response.data.token
                    _event.send(UiEvent.NavToHome)
                }

                else -> null
            }
        }
    }

    fun setUsername(username: String) {
        _state.update {
            it.copy(
                username = username
            )
        }
    }

    fun setEmail(email: String) {
        _state.update {
            it.copy(
                email = email
            )
        }
    }

    fun setPassword(password: String) {
        _state.update {
            it.copy(
                password = password
            )
        }
    }

    fun switchAuthType() {
        val authType = if (_state.value.authType == AuthType.SIGN_UP) {
            AuthType.SIGN_IN
        } else {
            AuthType.SIGN_UP
        }
        _state.update {
            it.copy(
                authType = authType
            )
        }
    }

    fun checkToken() {
        viewModelScope.launch {
            if (prefs.token.isNotEmpty()) {
                _event.send(UiEvent.NavToHome)
            }
        }
    }
}