package com.oscarpino.domain.repository

import com.oscarpino.core.BaseResponse
import com.oscarpino.domain.model.Disney

interface DisneyRepository {

    suspend fun getCharacters(): BaseResponse<List<Disney>>
}