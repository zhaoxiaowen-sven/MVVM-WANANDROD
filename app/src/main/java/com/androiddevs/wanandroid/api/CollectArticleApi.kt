package com.androiddevs.wanandroid.api

import com.androiddevs.wanandroid.models.article.WanResponse
import retrofit2.Response
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/8
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
interface CollectArticleApi {

    @POST("lg/collect/{id}/json")
    suspend fun collect(@Path("id") id: Int): Response<WanResponse<String>>

    @POST("lg/uncollect_originId/{id}/json")
    suspend fun unCollect(@Path("id") id: Int): Response<WanResponse<String>>
}