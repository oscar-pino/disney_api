package com.oscarpino.disney_api.characters.ui.state

import com.oscarpino.domain.model.Disney

data class CharactersState(
    val loading: Boolean = true,
    val list: List<Disney> = emptyList(),
    val error: Boolean = false
)