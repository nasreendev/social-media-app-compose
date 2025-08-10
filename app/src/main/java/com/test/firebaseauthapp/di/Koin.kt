package com.test.firebaseauthapp.di

import com.test.firebaseauthapp.data.network.AuthApi
import com.test.firebaseauthapp.data.network.provideHttpClient
import com.test.firebaseauthapp.data.prefs.MyPrefs
import com.test.firebaseauthapp.data.repository.AuthRepositoryImpl
import com.test.firebaseauthapp.data.repository.CommentRepositoryImpl
import com.test.firebaseauthapp.data.repository.PostRepositoryImpl
import com.test.firebaseauthapp.data.repository.UserRepositoryImpl
import com.test.firebaseauthapp.domain.repository.AuthRepository
import com.test.firebaseauthapp.domain.repository.CommentRepository
import com.test.firebaseauthapp.domain.repository.PostRepository
import com.test.firebaseauthapp.domain.repository.UserRepository
import com.test.firebaseauthapp.presentation.auth.AuthViewModel
import com.test.firebaseauthapp.presentation.comment.CommentViewModel
import com.test.firebaseauthapp.presentation.home.HomeViewModel
import com.test.firebaseauthapp.presentation.user.UserViewModel
import com.test.firebaseauthapp.presentation.profile.ProfileViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::AuthViewModel)
    viewModelOf(::UserViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::CommentViewModel)
    viewModelOf(::HomeViewModel)
    singleOf(::AuthApi)
    singleOf(::AuthRepositoryImpl) {
        bind<AuthRepository>()
    }
    singleOf(::UserRepositoryImpl) {
        bind<UserRepository>()
    }
    singleOf(::CommentRepositoryImpl) {
        bind<CommentRepository>()
    }
    singleOf(::PostRepositoryImpl) {
        bind<PostRepository>()
    }
    singleOf(::provideHttpClient)
    singleOf(::MyPrefs)
}