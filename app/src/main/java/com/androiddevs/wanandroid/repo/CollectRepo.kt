package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.CollectApi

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