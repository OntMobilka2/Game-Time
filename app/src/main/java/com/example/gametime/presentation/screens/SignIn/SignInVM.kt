package com.example.gametime.presentation.screens.SignIn

import androidx.lifecycle.ViewModel
import com.example.gametime.presentation.screens.SignUp.SignUpState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * экран регистрации.
 *
 * Дата создания: 23-12-2026
 * Автор создания: Участник №1
 */

class SignIpVM() : ViewModel(){
    private val _state = MutableStateFlow(SignUpState())
    val state = _state.asStateFlow()

    fun Email(
        newEmail: String
    ){
        _state.update {
            it.copy(email = newEmail)
        }
    }

    fun Password(
        newPassword: String
    ){
        _state.update {
            it.copy(password = newPassword)
        }
    }
}