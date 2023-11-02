package com.androiddevs.wanandroid.api

import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.home.Banner
import com.androiddevs.wanandroid.models.article.WanArticlePage
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
interface HomeApi {
    @GET("article/list/{page}/json")
    suspend fun getHomeArticles(@Path("page") page : Int) : Response<WanResponse<WanArticlePage>>

    @GET("banner/json")
    suspend fun getBanner() : Response<WanResponse<List<Banner>>>
}