package com.androiddevs.wanandroid.api

import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.article.WanArticlePage
import com.androiddevs.wanandroid.models.project.ProjectCategory
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/1
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
interface ProjectApi {

    @GET("project/tree/json")
    suspend fun getProjectCategory(): Response<WanResponse<List<ProjectCategory>>>

    @GET("project/list/{page}/json")
    suspend fun getProject(
        @Path("page") page: Int,
        @Query("cid") id: Int
    ): Response<WanResponse<WanArticlePage>>
}