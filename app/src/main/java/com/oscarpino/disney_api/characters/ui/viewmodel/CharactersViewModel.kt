package com.oscarpino.disney_api.characters.ui.viewmodel

import androidx.lifecycle.viewModelScope
import com.oscarpino.core.BaseViewModel
import com.oscarpino.core.Factory
import com.oscarpino.core.ResultResponse
import com.oscarpino.data.api.ApiService
import com.oscarpino.data.repository.DisneyRepositoryImp
import com.oscarpino.disney_api.characters.data.Constants.BASE_URL
import com.oscarpino.disney_api.characters.ui.intent.CharactersIntent
import com.oscarpino.disney_api.characters.ui.state.CharactersState
import com.oscarpino.domain.usecase.GetAllCharactersUseCase
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CharactersViewModel : BaseViewModel<CharactersState, CharactersIntent>(CharactersState()) {

    val getAllCharactersUseCase = GetAllCharactersUseCase(

        DisneyRepositoryImp(
            Factory.apiServiceFactory(
                apiClass = ApiService::class.java,
                baseUrl = BASE_URL
            )
        )
    )

    override fun sendIntent(intent: CharactersIntent) {
        handleIntent(intent)
    }

    override fun handleIntent(intent: CharactersIntent) {
        when (intent) {
            is CharactersIntent.GeAllCharacters -> getCharacters()
        }
    }

    override fun setState(state: CharactersState) {
        _state.update { _ ->
            state
        }
    }

    private fun getCharacters() {
        viewModelScope.launch {
            val response = getAllCharactersUseCase.execute()

            when (response.result) {
                ResultResponse.SUCCESSFUL -> {
                    response.payload?.let { it ->
                        setState(_state.value.copy(loading = false, list = it))
                    }
                }

                ResultResponse.ERROR -> {}
            }
        }
    }
}