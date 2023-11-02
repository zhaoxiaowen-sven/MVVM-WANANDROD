package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.NavigationApi
import com.androiddevs.wanandroid.api.WanApiFactory

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class NavigationRepo {
    private val api = WanApiFactory.create(NavigationApi::class.java)

    suspend fun getNetSiteNavigation() = api.getNetSiteNavigation()
    suspend fun getKnowledgeNavigation() = api.getKnowledgeNavigation()
    suspend fun getKnowledgeNaviArticle(page : Int, cid : Int) = api.getKnowledgeNaviArticle(page, cid)
}