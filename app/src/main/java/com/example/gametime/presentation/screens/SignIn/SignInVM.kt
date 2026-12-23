package com.example.gametime.presentation.screens.SignIn

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignInVM() : ViewModel(){
    private val _state = MutableStateFlow(SignInState())
    val state = _state.asStateFlow()

    fun Mail(
        newMail: String
    ){
        _state.update {
            it.copy(mail = newMail)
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