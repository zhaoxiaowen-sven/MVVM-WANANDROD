package com.androiddevs.wanandroid.vm

import android.app.Application
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.androiddevs.mvvmnewsapp.NewsApplication
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.models.WanResponse
import com.androiddevs.wanandroid.models.home.Article
import com.androiddevs.wanandroid.repo.HomeRepo
import kotlinx.coroutines.launch
import retrofit2.Response

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeViewModel(val app: Application, private val homeRepo: HomeRepo) : AndroidViewModel(app) {

    class HomeViewModelFactory(val app: Application, private val homeRepo: HomeRepo) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(app, homeRepo) as T
        }
    }

    private val _homePageData = MutableLiveData<ApiResult<WanResponse<Article>>>()
    val homePageData: LiveData<ApiResult<WanResponse<Article>>>
        get() = _homePageData

    private var homePageResponse: WanResponse<Article>? = null

    private var homePageIndex = 0

    init {
        getHomeArticles()
    }

    fun getHomeArticles() {
        viewModelScope.launch {
            _homePageData.postValue(ApiResult.Loading())
            try {
                if (hasInternetConnection()) {
                    val result = homeRepo.getHomeArticles(homePageIndex)
                    _homePageData.postValue(handleHomeResponse(result))
                } else {
                    _homePageData.postValue(ApiResult.Error(null, "no network"))
                }
            } catch (e: Exception) {
                _homePageData.postValue(ApiResult.Error(null, e.message.toString()))
            }
        }
    }

    private fun handleHomeResponse(result: Response<WanResponse<Article>>): ApiResult<WanResponse<Article>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
                homePageIndex++
                if (homePageResponse != null) {
                    // 组合数据
                    homePageResponse?.data0?.articleData?.let { oldArticles ->
                        response.data0.articleData.addAll(0, oldArticles)
                    }
                }
                homePageResponse = response
                return (ApiResult.Success(homePageResponse))
            }
        }
        return ApiResult.Error(null, result.message())
    }


    private fun hasInternetConnection(): Boolean {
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