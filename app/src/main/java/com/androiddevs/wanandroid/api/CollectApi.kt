package com.androiddevs.wanandroid.api

import com.androiddevs.wanandroid.models.article.WanArticlePage
import com.androiddevs.wanandroid.models.article.WanResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface CollectApi {
    @GET("lg/collect/list/{page}/json")
    suspend fun getCollectArticles(@Path("page") page : Int) : Response<WanResponse<WanArticlePage>>
}
