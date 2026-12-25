package com.example.gametime.presentation.screens.SignUp

/**
 * Data-класс с сотояниями для экрана регистрации.
 *
 * Дата создания: 23-12-2026
 * Автор создания: Участник №1
 */
data class SignUpState (
    var full_name: String = "",
    var user_name: String = "",
    var phone: String = "",
    var email: String = "",
    var password: String = "",
    var conf_password: String = ""
)