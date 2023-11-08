package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.CollectApi
import retrofit2.Response
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/7
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class CollectRepo(private val api: CollectApi) {
    suspend fun getCollectArticles(page: Int) = api.getCollectArticles(page)
}