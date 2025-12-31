package com.giannk.featurelogin.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.giannk.domain.usecase.LoginUseCase

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
): ViewModel() {
    var state by mutableStateOf(LoginState())
        private set

    fun updateUsername(u: String) { state = state.copy(username = u) }
    fun updatePassword(p: String) { state = state.copy(password = p) }

    fun onLogin() = viewModelScope.launch {
        state = state.copy(loading = true)
        try {
            val user = loginUseCase(state.username, state.password)
            state = state.copy(loading = false, user = user)
        } catch (e: Exception) {
            state = state.copy(loading = false, error = e.localizedMessage)
        }
    }
}
