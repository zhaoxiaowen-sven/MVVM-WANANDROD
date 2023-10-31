package com.androiddevs.wanandroid.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
object WanApiFactory {

    private const val WAN_URL = "https://www.wanandroid.com"
    private val loggingInterceptor = HttpLoggingInterceptor()
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
//        .callTimeout(10 * 1000L, TimeUnit.MILLISECONDS)
//        .readTimeout(10 * 1000L, TimeUnit.MILLISECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(WAN_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun <T> create(api: Class<T>): T {
        return retrofit.create(api)
    }
}