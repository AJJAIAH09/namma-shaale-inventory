package com.example.nammashaale.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseUser
import com.example.nammashaale.repository.AuthRepository
import com.example.nammashaale.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _loginState =
        MutableStateFlow<Resource<FirebaseUser>?>(null)

    val loginState:
            StateFlow<Resource<FirebaseUser>?> = _loginState

    fun login(
        email: String,
        password: String
    ) {

        viewModelScope.launch {

            _loginState.value = Resource.Loading()

            _loginState.value =
                repository.login(email, password)
        }
    }

    fun register(
        email: String,
        password: String
    ) {

        viewModelScope.launch {

            _loginState.value = Resource.Loading()

            _loginState.value =
                repository.register(email, password)
        }
    }
}