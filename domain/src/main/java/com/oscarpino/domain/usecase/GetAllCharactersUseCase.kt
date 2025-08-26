package com.oscarpino.domain.usecase

import com.oscarpino.core.BaseResponse
import com.oscarpino.core.BaseUseCase
import com.oscarpino.domain.model.Disney
import com.oscarpino.domain.repository.DisneyRepository

class GetAllCharactersUseCase(private val repository: DisneyRepository): BaseUseCase<BaseResponse<List<Disney>>>(){

    override suspend  fun execute(): BaseResponse<List<Disney>> {
        return repository.getCharacters()
    }
}