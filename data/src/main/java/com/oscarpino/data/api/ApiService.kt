package com.oscarpino.data.api

import com.oscarpino.data.model.DisneyResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("character")
    suspend fun getAllCharacters(): Response<DisneyResponse>
}