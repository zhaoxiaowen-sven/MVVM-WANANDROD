package com.androiddevs.mviapp

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/9
 * @Email : 
 * @Company : 
 * @Description :
 */
class ApiHelperImpl(private val apiService: ApiService) : ApiHelper {
    override suspend fun getUsers(): List<User> {
        return apiService.getUsers()
    }
}