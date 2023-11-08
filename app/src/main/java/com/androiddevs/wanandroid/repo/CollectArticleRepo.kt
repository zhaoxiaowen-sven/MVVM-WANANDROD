package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.CollectArticleApi
import retrofit2.http.POST

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/8
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class CollectArticleRepo(private val api: CollectArticleApi) {

    suspend fun collect(id: Int) = api.collect(id)


    suspend fun unCollect(id: Int) = api.unCollect(id)
}