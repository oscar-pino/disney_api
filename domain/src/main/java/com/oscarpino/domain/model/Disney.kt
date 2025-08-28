package com.oscarpino.domain.model

data class Disney(
    val id:Int = 0,
    val films:List<String> = emptyList(),
    val shortFilms:List<String> = emptyList(),
    val tvShows:List<String> = emptyList(),
    val videoGames:List<String> = emptyList(),
    val parkAttractions:List<String> = emptyList(),
    val allies:List<String> = emptyList(),
    val enemies:List<String> = emptyList(),
    val name:String = "",
    val imageUrl:String = "",
    val url:String = "",
    val show: Boolean = true
)