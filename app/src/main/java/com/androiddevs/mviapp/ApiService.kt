package com.androiddevs.mviapp

import retrofit2.http.GET

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/9
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}