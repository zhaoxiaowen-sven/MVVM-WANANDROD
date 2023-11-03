package com.androiddevs.wanandroid.hilt

import retrofit2.http.GET

interface MyApi {

    @GET("test")
    suspend fun doNetworkCall()
}
