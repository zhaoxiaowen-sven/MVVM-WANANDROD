package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.NaviApi
import javax.inject.Inject

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class NaviRepo @Inject constructor(private val api: NaviApi) {
    suspend fun getNetSiteNavigation() = api.getNetSiteNavigation()
    suspend fun getKnowledgeNavigation() = api.getKnowledgeNavigation()
    suspend fun getKnowledgeNaviArticle(page: Int, cid: Int) =
        api.getKnowledgeNaviArticle(page, cid)
}