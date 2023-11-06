package com.androiddevs.wanandroid.vm

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.models.article.WanArticlePage
import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.repo.HomeRepo
import dagger.Lazy
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Response
import javax.inject.Inject

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@HiltViewModel
class HomeViewModel @Inject constructor(val app: Application, private val homeRepo: HomeRepo) :
    BaseViewModel(app) {

//    class HomeViewModelFactory(val app: Application, private val homeRepo: HomeRepo) :
//        ViewModelProvider.Factory {
//        @Suppress("UNCHECKED_CAST")
//        override fun <T : ViewModel> create(modelClass: Class<T>): T {
//            return HomeViewModel(app, homeRepo) as T
//        }
//    }

    private val _homePageData = MutableStateFlow<ApiResult<WanResponse<WanArticlePage>>>(ApiResult.Loading())
    val homePageData: StateFlow<ApiResult<WanResponse<WanArticlePage>>>
        get() = _homePageData

    private var homePageResponse: WanResponse<WanArticlePage>? = null

    private var homePageIndex = 0

    init {
        getHomeArticles()
    }

    fun getHomeArticles() {
        viewModelScope.launch {
            _homePageData.value = ApiResult.Loading()
            try {
                if (hasInternetConnection()) {
                    val result = homeRepo.getHomeArticles(homePageIndex)
                    _homePageData.value = handleHomeResponse(result)
                } else {
                    _homePageData.value = ApiResult.Error(null, "no network")
                }
            } catch (e: Exception) {
                _homePageData.value = ApiResult.Error(null, e.message.toString())
            }
        }
    }

    private fun handleHomeResponse(result: Response<WanResponse<WanArticlePage>>): ApiResult<WanResponse<WanArticlePage>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
                homePageIndex++
                if (homePageResponse != null) {
                    // 组合数据
                    homePageResponse?.data0?.articles?.let { oldArticles ->
                        response.data0.articles.addAll(0, oldArticles)
                    }
                }
                homePageResponse = response
                return (ApiResult.Success(homePageResponse))
            }
        }
        return ApiResult.Error(null, result.message())
    }
}