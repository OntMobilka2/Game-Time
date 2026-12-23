package com.example.gametime.SignUp

data class SignUpState (
    var full_name: String = "",
    var user_name: String = "",
    var phone: String = "",
    var email: String = "",
    var password: String = "",
    var conf_password: String = ""
)