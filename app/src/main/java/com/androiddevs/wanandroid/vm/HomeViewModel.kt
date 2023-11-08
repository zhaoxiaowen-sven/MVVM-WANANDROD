package com.androiddevs.wanandroid.vm

import android.app.Application
import android.util.Log
import androidx.lifecycle.viewModelScope
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.models.article.Article
import com.androiddevs.wanandroid.models.article.WanArticlePage
import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.repo.CollectArticleRepo
import com.androiddevs.wanandroid.repo.HomeRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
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
class HomeViewModel @Inject constructor(
    val app: Application,
    private val homeRepo: HomeRepo,
    private val collectArticleRepo: CollectArticleRepo
) :
    BaseViewModel(app) {

//    class HomeViewModelFactory(val app: Application, private val homeRepo: HomeRepo) :
//        ViewModelProvider.Factory {
//        @Suppress("UNCHECKED_CAST")
//        override fun <T : ViewModel> create(modelClass: Class<T>): T {
//            return HomeViewModel(app, homeRepo) as T
//        }
//    }

    private val _homePageData =
        MutableStateFlow<ApiResult<WanResponse<WanArticlePage>>>(ApiResult.Loading())
    val homePageData: StateFlow<ApiResult<WanResponse<WanArticlePage>>>
        get() = _homePageData.asStateFlow()

    private var homePageResponse: WanResponse<WanArticlePage>? = null

    private var homePageIndex = 0

    private val _collectData = MutableSharedFlow<ApiResult<WanResponse<Article>>>()
    // user sharedflow to deal userclick response
    val collectData: SharedFlow<ApiResult<WanResponse<Article>>>
        get() = _collectData.asSharedFlow()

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

    fun collect(article : Article) = viewModelScope.launch {
        Log.i("zxw", "collect111")
        _collectData.emit(ApiResult.Loading())
        try {
            if (hasInternetConnection()) {
                val result = collectArticleRepo.collect(article.id)
                Log.i("zxw", "collect222")
                _collectData.emit(handleCollectResponse(article, result))
            } else {
                _collectData.emit( ApiResult.Error(null, "no network"))
            }
        } catch (e: Exception) {
            _collectData.emit(ApiResult.Error(null, e.message.toString()))
        }
    }

    fun unCollect(article : Article) = viewModelScope.launch {
        Log.i("zxw", "unCollect111")
        _collectData.emit(ApiResult.Loading())
        try {
            if (hasInternetConnection()) {
                val result = collectArticleRepo.unCollect(article.id)
                Log.i("zxw", "unCollect222")

                _collectData.emit( handleCollectResponse(article, result))
            } else {
                _collectData.emit( ApiResult.Error(null, "no network"))
            }
        } catch (e: Exception) {
            _collectData.emit( ApiResult.Error(null, e.message.toString()))
        }
    }


    private fun handleCollectResponse(article: Article, result: Response<WanResponse<String>>): ApiResult<WanResponse<Article>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
                if (response.errorCode == 0) {
                    Log.i("zxw", "handleCollectResponse = ${response.errorCode}")
                    return (ApiResult.Success(WanResponse(article, 0, "")))
                } else {
                    return (ApiResult.Error(null, response.errorMsg))
                }
            }
        }
        return ApiResult.Error(null, result.message())
    }

}