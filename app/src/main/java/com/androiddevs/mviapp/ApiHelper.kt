package com.androiddevs.mviapp

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/9
 * @Email : 
 * @Company : 
 * @Description :
 */
interface ApiHelper {

    suspend fun getUsers(): List<User>

}