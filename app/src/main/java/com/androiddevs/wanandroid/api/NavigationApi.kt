package com.androiddevs.wanandroid.api

import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.article.Article
import com.androiddevs.wanandroid.models.knowledge.KnowledgeCategory
import com.androiddevs.wanandroid.models.navi.Navi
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
    suspend fun getNavigation() : Response<WanResponse<List<Navi>>>

    @GET("tree/json")
    suspend fun getKnowledgeCategory() : Response<WanResponse<KnowledgeCategory>>
}