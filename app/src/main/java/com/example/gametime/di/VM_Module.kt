package com.example.gametime.di

import com.example.gametime.presentation.screens.SignIn.SignIpVM
import com.example.gametime.presentation.screens.SignUp.SignUpVM
import com.example.gametime.presentation.screens.schedule.Schedule_VM
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val VM_Module = module {
    viewModelOf(::SignUpVM)
    viewModelOf(::SignIpVM)
    viewModelOf(::Schedule_VM)

}