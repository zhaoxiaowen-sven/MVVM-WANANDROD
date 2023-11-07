package com.androiddevs.wanandroid.api

import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.login.LoginBean
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/7
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
interface LoginApi {
    @FormUrlEncoded
    @POST("user/login")
    suspend fun login(@Field("username") userName: String, @Field("password") password: String): Response<WanResponse<LoginBean>>
}