package com.oscarpino.disney_api.characters.ui.intent

sealed interface CharactersIntent {
    object GeAllCharacters: CharactersIntent
    object ShowAllCharactes: CharactersIntent
    data class FilterByName(val text:String): CharactersIntent
}