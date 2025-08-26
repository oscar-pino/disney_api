package com.oscarpino.data.mapper
import com.oscarpino.data.model.DisneyRemote
import com.oscarpino.domain.model.Disney

fun List<DisneyRemote>.toDisneys(): List<Disney>{

    val list:List<Disney> = this.map {
        Disney(
        id = it.id,
        films = it.films,
        shortFilms = it.films,
        tvShows = it.tvShows,
        videoGames = it.videoGames,
        parkAttractions = it.parkAttractions,
        allies = it.allies,
        enemies = it.enemies,
        name = it.name,
        imageUrl  = it.imageUrl,
        url  = it.url
        )
    }
    return  list.toList()
}