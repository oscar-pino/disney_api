package com.oscarpino.data.repository

import com.oscarpino.core.BaseResponse
import com.oscarpino.core.ResultResponse
import com.oscarpino.data.api.ApiService
import com.oscarpino.data.mapper.toDisneys
import com.oscarpino.domain.model.Disney
import com.oscarpino.domain.repository.DisneyRepository

class DisneyRepositoryImp(private val api: ApiService): DisneyRepository {

    override suspend fun getCharacters(): BaseResponse<List<Disney>> {

        return try {

            val response = api.getAllCharacters()

            when(response.code()){
                200->{
                    response.body()?.let {
                        BaseResponse(result = ResultResponse.SUCCESSFUL,payload = it.characters.toDisneys())
                    }?:run{
                        BaseResponse(result = ResultResponse.ERROR,payload = null)
                    }
                }

                400->BaseResponse(result = ResultResponse.ERROR,payload = null)

                else->BaseResponse(result = ResultResponse.ERROR,payload = null)
            }


        }catch (e: Exception){
            BaseResponse(result = ResultResponse.ERROR,payload = null)
        }
    }
    }