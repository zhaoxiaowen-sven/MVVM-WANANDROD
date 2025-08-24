package com.androiddevs.mvvmnewsapp.api

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/26
 * @Email : 
 * @Company : 
 * @Description :
 */
sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null

) {

    class Success<T>(data:T): Resource<T>(data)

    class Error<T>(message: String?, data: T? = null): Resource<T>(data, message)

    class Loading<T>: Resource<T>()
}