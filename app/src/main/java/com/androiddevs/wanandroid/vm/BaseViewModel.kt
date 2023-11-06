package com.androiddevs.wanandroid.vm

import android.app.Application
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import androidx.lifecycle.AndroidViewModel
import com.androiddevs.mvvmnewsapp.NewsApplication
import com.androiddevs.wanandroid.api.ApiResult
import retrofit2.Response

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/1
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
open class BaseViewModel(app: Application) : AndroidViewModel(app) {

    suspend fun <T> getData(block: suspend () -> Response<T>): ApiResult<T> {
        runCatching {
            if (hasInternetConnection()) {
                block()
            } else {
                throw Exception("no network")
            }
        }.onSuccess {
            return handleResponse(it)
        }.onFailure {
            return handleError(it)
        }
        return ApiResult.Error(null, "empty result")
//        return try {
//            if (hasInternetConnection()) {
//                handleResponse(block())
//            } else {
//                ApiResult.Error(null, "no network")
//            }
//        } catch (e: Exception) {
//            ApiResult.Error(null, e.message.toString())
//        }
    }

    private fun <T> handleError(it: Throwable): ApiResult<T> {
       return ApiResult.Error(null, "${it.message}")
    }

    private fun <T> handleResponse(response: Response<T>): ApiResult<T> {
        if (response.isSuccessful) {
            response.body()?.let { body ->
                handleResponseResult(body)
            }
        }
        return ApiResult.Error(null, response.message())
    }

     fun <T> handleResponseResult(body: T) : T? {
         return null
     }


    fun hasInternetConnection(): Boolean {
        val connectivityManager =
            getApplication<NewsApplication>().getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val activeNetWork = connectivityManager.activeNetwork ?: return false
            val capabilities =
                connectivityManager.getNetworkCapabilities(activeNetWork) ?: return false
            return when {
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
                else -> false
            }

        } else {
            connectivityManager.activeNetworkInfo?.run {
                return when (type) {
                    ConnectivityManager.TYPE_WIFI -> true
                    ConnectivityManager.TYPE_MOBILE -> true
                    ConnectivityManager.TYPE_ETHERNET -> true
                    else -> false
                }
            }
        }
        return false
    }
}