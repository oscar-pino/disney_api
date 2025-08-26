package com.oscarpino.data.model

import com.google.gson.annotations.SerializedName

data class DisneyRemote(
        @SerializedName("id") val id:Int = 0,
        @SerializedName("films") val films:List<String> = emptyList(),
        @SerializedName("shortFilms") val shortFilms:List<String> = emptyList(),
        @SerializedName("tvShows") val tvShows:List<String> = emptyList(),
        @SerializedName("videoGames") val videoGames:List<String> = emptyList(),
        @SerializedName("parkAttractions") val parkAttractions:List<String> = emptyList(),
        @SerializedName("allies") val allies:List<String> = emptyList(),
        @SerializedName("enemies") val enemies:List<String> = emptyList(),
        @SerializedName("name") val name:String = "",
        @SerializedName("imageUrl") val imageUrl:String = "",
        @SerializedName("url") val url:String = ""
    )