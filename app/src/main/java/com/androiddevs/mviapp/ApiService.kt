package com.androiddevs.mviapp

import retrofit2.http.GET

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/9
 * @Email : 
 * @Company : 
 * @Description :
 */
interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}