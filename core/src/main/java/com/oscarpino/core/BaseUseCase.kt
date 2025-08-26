package com.oscarpino.core

abstract class BaseUseCase<R> {
    abstract suspend fun execute(): R
}

abstract class BaseUseWithParams<R, P> {
    abstract suspend fun execute(params: P): R
}