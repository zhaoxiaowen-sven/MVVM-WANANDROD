package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.ProjectApi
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
class ProjectRepo(private val api: ProjectApi) {

    @GET("project/tree/json")
    suspend fun getProjectCategory() = api.getProjectCategory()

    @GET("project/list/{page}/json")
    suspend fun getProjectArticles(@Query("cid") id: Int, @Path("page") page: Int) =
        api.getProject(page, id)
}