package com.androiddevs.wanandroid.api

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
sealed class ApiResult<out T>(val result: T? = null, val message: String?= null) {

    companion object {
        const val INIT = "init"
    }
    class Success<T>(result: T?, message: String? = null) : ApiResult<T>(result, message)

    class Error<T>(result: T? = null, message: String) : ApiResult<T>(result, message)

    class Loading<T>() : ApiResult<T>()
}