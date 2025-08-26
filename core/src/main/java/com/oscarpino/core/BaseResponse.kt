package com.oscarpino.core

data class BaseResponse<T>(val result: ResultResponse, val payload:T? = null)

enum class ResultResponse{
    SUCCESSFUL,
    ERROR
}