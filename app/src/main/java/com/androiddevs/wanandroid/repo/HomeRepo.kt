package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.HomeApi
import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.home.Banner
import retrofit2.Response

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeRepo constructor(private val api: HomeApi) {
    suspend fun getHomeArticles(page: Int) = api.getHomeArticles(page)

    suspend fun getBanner(): Response<WanResponse<List<Banner>>> = api.getBanner()
}