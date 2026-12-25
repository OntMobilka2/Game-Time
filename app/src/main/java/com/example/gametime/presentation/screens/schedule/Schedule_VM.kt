package com.example.gametime.presentation.screens.schedule

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 *  ViewModel для экрана Login.
 *
 * Дата создания: 23-12-2026
 * Автор создания: Участник №1
 */

class Schedule_VM() : ViewModel(){
    private val _state = MutableStateFlow(ScheduleState())
    val state = _state.asStateFlow()

    fun GameName(
        newGameName: String
    ){
        _state.update {
            it.copy(gameName = newGameName)
        }
    }

    fun Category(
        newCategory: String
    ){
        _state.update {
            it.copy(category = newCategory)
        }
    }

    fun WinningPrice(
        newWinningPrice: String
    ){
        _state.update {
            it.copy(winningPrice = newWinningPrice)
        }
    }

    fun Description(
        newDescription: String
    ){
        _state.update {
            it.copy(description = newDescription)
        }
    }
}