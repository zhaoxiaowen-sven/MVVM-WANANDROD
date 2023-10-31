package com.androiddevs.wanandroid.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.models.WanResponse
import com.androiddevs.wanandroid.models.home.Article
import com.androiddevs.wanandroid.repo.HomeRepo
import kotlinx.coroutines.launch
import retrofit2.Response
import retrofit2.http.Path

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeViewModel(private val homeRepo: HomeRepo) : ViewModel() {

    private val _homePageData = MutableLiveData<ApiResult<WanResponse<Article>>>()
    val homePageData : LiveData<ApiResult<WanResponse<Article>>>
        get() = _homePageData

    init {
        getHomeArticles(0)
    }

    fun getHomeArticles(@Path("page") page : Int)  {
        viewModelScope.launch {
            _homePageData.postValue(ApiResult.Loading())
            try {
                val result = homeRepo.getHomeArticles(page)
                if (result.isSuccessful) {
                    result.body()?.let {
                        _homePageData.postValue(ApiResult.Success(it))
                    }
                } else {
                    _homePageData.postValue(ApiResult.Error(null, "no message"))
                }
            } catch (e : Exception) {
                _homePageData.postValue(ApiResult.Error(null, e.message.toString()))
            }
        }
    }

    class HomeViewModelFactory(private val homeRepo: HomeRepo) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(homeRepo) as T
        }
    }

}