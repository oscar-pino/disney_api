package com.oscarpino.core

import io.nerdythings.okhttp.profiler.OkHttpProfilerInterceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Factory {

    private fun retrofitFactory(baseUrl: String): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .client(getOkhttpClient())
            .build()
    }

    fun getOkhttpClient(): OkHttpClient{
        return OkHttpClient.Builder().addInterceptor(OkHttpProfilerInterceptor()).build()
    }
    fun<T> apiServiceFactory(baseUrl: String, apiClass: Class<T>): T{
        return retrofitFactory(baseUrl).create<T>(apiClass)
    }

}