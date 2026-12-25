package com.example.gametime.presentation.screens.SignUp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 *  ViewModel для экрана регистрации.
 *
 * Дата создания: 23-12-2026
 * Автор создания: Участник №1
 */

class SignUpVM() : ViewModel(){
    private val _state = MutableStateFlow(SignUpState())
    val state = _state.asStateFlow()

    fun FullName(
        newFullName: String
    ){
        _state.update {
            it.copy(full_name = newFullName)
        }
    }

    fun UserName(
        newUserName: String
    ){
        _state.update {
            it.copy(user_name = newUserName)
        }
    }

    fun Phone(
        newPhone: String
    ){
        _state.update {
            it.copy(phone = newPhone)
        }
    }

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

    fun ConfPassword(
        newConfPassword: String
    ){
        _state.update {
            it.copy(conf_password = newConfPassword)
        }
    }

}