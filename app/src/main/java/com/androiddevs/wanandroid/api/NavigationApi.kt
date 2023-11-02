package com.androiddevs.wanandroid.api

import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.navi.KnowledgeNavi
import com.androiddevs.wanandroid.models.navi.NetNavi
import retrofit2.Response
import retrofit2.http.GET

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.NavigationRepo
 * @Description :
 */
interface NavigationApi {
    @GET("navi/json")
    suspend fun getNetSiteNavigation() : Response<WanResponse<List<NetNavi>>>

    @GET("tree/json")
    suspend fun getKnowledgeNavigation() : Response<WanResponse<List<KnowledgeNavi>>>
}