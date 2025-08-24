package com.androiddevs.mviapp

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/9
 * @Email : 
 * @Company : 
 * @Description :
 */
class MainRepository(private val apiHelper: ApiHelper) {

    suspend fun getUsers() = apiHelper.getUsers()

}