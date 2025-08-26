package com.oscarpino.core

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow

abstract class BaseViewModel<S, I>(private val initialValue: S): ViewModel() {
    protected val _state = MutableStateFlow<S>(initialValue)
    val state: StateFlow<S> = _state

    abstract fun sendIntent(intent: I)

    protected abstract fun handleIntent(intent: I)

    protected abstract fun setState(state: S)

}