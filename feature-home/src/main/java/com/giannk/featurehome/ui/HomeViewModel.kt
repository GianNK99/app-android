package com.giannk.featurehome.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.giannk.domain.usecase.GetUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeState(val loading: Boolean = false, val name: String? = null)

@HiltViewModel
class HomeViewModel @Inject constructor(private val getUser: GetUserUseCase): ViewModel() {
    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state

    fun load(id: Int) = viewModelScope.launch {
        _state.value = HomeState(loading = true)
        try {
            val u = getUser(id)
            _state.value = HomeState(loading = false, name = u.name)
        } catch (e: Exception) {
            _state.value = HomeState(loading = false, name = "Error: ${e.localizedMessage}")
        }
    }
}
