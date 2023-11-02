package com.androiddevs.wanandroid.api

import com.androiddevs.wanandroid.models.article.WanArticlePage
import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.navi.KnowledgeNavi
import com.androiddevs.wanandroid.models.navi.NetNavi
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.NavigationRepo
 * @Description :
 */
interface NavigationApi {
    @GET("navi/json")
    suspend fun getNetSiteNavigation(): Response<WanResponse<List<NetNavi>>>

    @GET("tree/json")
    suspend fun getKnowledgeNavigation(): Response<WanResponse<List<KnowledgeNavi>>>

    @GET("article/list/{page}/json")
    suspend fun getKnowledgeNaviArticle(
        @Path("page") page: Int,
        @Query("cid") cid: Int
    ): Response<WanResponse<WanArticlePage>>
}