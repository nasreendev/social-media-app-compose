package com.test.firebaseauthapp.presentation.auth

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.test.firebaseauthapp.core.VerticalSpace
import com.test.firebaseauthapp.presentation.auth.AuthType.*

@Composable
fun AuthScreen(
    viewModel: AuthViewModel = koinViewModel(),
    navToHome: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.checkToken()
    }
    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                UiEvent.NavToHome -> {
                    navToHome.invoke()
                }

                is UiEvent.ShowToast -> {
                    Toast.makeText(context, event.msg, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (state.authType == SIGN_UP) {
            OutlinedTextField(
                value = state.username,
                onValueChange = {
                    viewModel.setUsername(it)
                },
                label = {
                    Text("Username")
                }
            )
            VerticalSpace()
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text("Make Account Public?")
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = state.isPublic,
                    onCheckedChange = { viewModel.setAccountVisibility(it) }
                )
            }
        }
        OutlinedTextField(
            value = state.email,
            onValueChange = {
                viewModel.setEmail(it)
            },
            label = {
                Text("Email")
            }
        )
        VerticalSpace()
        OutlinedTextField(
            value = state.password,
            onValueChange = {
                viewModel.setPassword(it)
            },
            label = {
                Text("Password")
            }
        )
        VerticalSpace()
        Button(
            onClick = {
                when (state.authType) {
                    SIGN_UP -> viewModel.signUp()
                    SIGN_IN -> viewModel.signIn()
                }
            }
        ) {
            Text(
                text = when (state.authType) {
                    SIGN_UP -> "Sign Up"
                    SIGN_IN -> "Sign In"
                }
            )
        }
        VerticalSpace()

        Text(
            text = when (state.authType) {
                SIGN_IN -> "Don't have an account? Sign up"
                SIGN_UP -> "Already have an account? Sign in"
            },
            fontSize = 14.sp,
            modifier = Modifier
                .padding(8.dp)
                .clickable {
                    viewModel.switchAuthType()
                }
        )
        VerticalSpace()
        if (state.authType == SIGN_IN) {
            Text(
                text = "Forgot Password",
                fontSize = 14.sp,
                modifier = Modifier
                    .padding(8.dp)
                    .clickable {}
            )
        }
    }
}