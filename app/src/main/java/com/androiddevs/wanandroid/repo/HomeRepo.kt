package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.HomeApi
import com.androiddevs.wanandroid.api.WanApiFactory
import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.home.Banner
import retrofit2.Response
import retrofit2.http.Path

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeRepo() {
    private val homeApi = WanApiFactory.create(HomeApi::class.java)

    suspend fun getHomeArticles(@Path("page") page : Int) = homeApi.getHomeArticles(page)

    suspend fun getBanner() : Response<WanResponse<List<Banner>>> = homeApi.getBanner()
}