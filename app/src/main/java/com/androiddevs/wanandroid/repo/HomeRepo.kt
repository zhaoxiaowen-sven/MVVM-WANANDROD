package com.androiddevs.wanandroid.repo

import android.util.Log
import com.androiddevs.wanandroid.api.HomeApi
import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.home.Banner
import dagger.Provides
import retrofit2.Response
import retrofit2.http.Path
import javax.inject.Inject

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeRepo constructor(private val api: HomeApi) {
    suspend fun getHomeArticles(@Path("page") page: Int) = api.getHomeArticles(page)

    suspend fun getBanner(): Response<WanResponse<List<Banner>>> = api.getBanner()
}