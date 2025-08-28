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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CharactersViewModel : BaseViewModel<CharactersState, CharactersIntent>(CharactersState()) {

    val querySearch = MutableStateFlow("")
    val getAllCharactersUseCase = GetAllCharactersUseCase(

        DisneyRepositoryImp(
            Factory.apiServiceFactory(
                apiClass = ApiService::class.java,
                baseUrl = BASE_URL
            )
        )
    )

    init {
        viewModelScope.launch {
            querySearch.collectLatest { text->

                // tendra un delay de 2 segundos antes de agarrar lo ultimo que le llegue (palabra)
                if (text.isEmpty()){
                    setState(state.value.copy(list = state.value.list.map {
                        it.copy(show = true)
                    }))
                }else{
                    setState(state.value.copy(list = state.value.list.map {
                        if (it.name.lowercase().contains(text.lowercase())) {
                            it.copy(show = true)
                        }else{
                            it.copy(show = false,)
                        }
                    }))
                }
            }
        }
    }

    override fun sendIntent(intent: CharactersIntent) {
        handleIntent(intent)
    }

    override fun handleIntent(intent: CharactersIntent) {
        when (intent) {
            is CharactersIntent.GeAllCharacters -> getCharacters()
            is CharactersIntent.ShowAllCharactes->{
                setState(state.value.copy(list = state.value.list.map {
                    it.copy(show = true)
                }))
            }
            is CharactersIntent.FilterByName->{
                viewModelScope.launch {
                    querySearch.emit(intent.text)
                }
            }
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
                        setState(_state.value.copy(loading = false, list = it.sortedBy { it.name }))
                    }
                }

                ResultResponse.ERROR -> {}
            }
        }
    }
}