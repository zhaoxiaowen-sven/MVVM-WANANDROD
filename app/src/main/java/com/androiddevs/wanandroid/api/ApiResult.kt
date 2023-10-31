package com.androiddevs.wanandroid.api

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
sealed class ApiResult<out T>(val result: T? = null, val message: String?= null) {

    class Success<T>(result: T?) : ApiResult<T>(result)

    class Error<T>(result: T? = null, message: String) : ApiResult<T>(result, message)

    class Loading<T>() : ApiResult<T>()
}