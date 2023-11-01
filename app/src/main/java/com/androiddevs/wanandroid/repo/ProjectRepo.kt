package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.ProjectApi
import com.androiddevs.wanandroid.api.WanApiFactory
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
class ProjectRepo {
    private val projectApi = WanApiFactory.create(ProjectApi::class.java)

    @GET("project/tree/json")
    suspend fun getProjectCategory() = projectApi.getProjectCategory()

    @GET("project/list/{page}/json")
    suspend fun getProjectArticles(@Query("cid") id: Int, @Path("page") page: Int) =
        projectApi.getProject(page, id)
}