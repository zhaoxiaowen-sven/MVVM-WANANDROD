package com.androiddevs.wanandroid.vm

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.models.article.WanArticlePage
import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.navi.KnowledgeNavi
import com.androiddevs.wanandroid.models.navi.NetNavi
import com.androiddevs.wanandroid.repo.NaviRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import retrofit2.Response
import javax.inject.Inject

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/1
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */

@HiltViewModel
class NavigationViewModel  @Inject constructor (val app: Application, private val repo: NaviRepo) :
    BaseViewModel(app) {

//    class Factory(val app: Application, private val repo: NavigationRepo) :
//        ViewModelProvider.Factory {
//        @Suppress("UNCHECKED_CAST")
//        override fun <T : ViewModel> create(modelClass: Class<T>): T {
//            return NavigationViewModel(app, repo) as T
//        }
//    }

    // 分类数据
    private val _netNavi = MutableLiveData<ApiResult<WanResponse<List<NetNavi>>>>()
    val netNavi: LiveData<ApiResult<WanResponse<List<NetNavi>>>>
        get() = _netNavi

    // 文章数据
    private val _knowledgeNavi = MutableLiveData<ApiResult<WanResponse<List<KnowledgeNavi>>>>()
    val knowledgeNavi: LiveData<ApiResult<WanResponse<List<KnowledgeNavi>>>>
        get() = _knowledgeNavi


    // 文章数据
    private val _knowledgeNaviArticle = MutableLiveData<ApiResult<WanResponse<WanArticlePage>>>()
    val knowledgeNaviArticle: LiveData<ApiResult<WanResponse<WanArticlePage>>>
        get() = _knowledgeNaviArticle

    private var wanResponse: WanResponse<WanArticlePage>? = null
    private var pageIndex = 0

    fun getNetSiteNavi() = viewModelScope.launch {
        _netNavi.postValue(ApiResult.Loading())
        try {
            if (hasInternetConnection()) {
                val result = repo.getNetSiteNavigation()
                _netNavi.postValue(handleCategoryResponse(result))
            } else {
                _netNavi.postValue(ApiResult.Error(null, "no network"))
            }
        } catch (e: Exception) {
            _netNavi.postValue(ApiResult.Error(null, e.message.toString()))
        }
    }

    private fun handleCategoryResponse(result: Response<WanResponse<List<NetNavi>>>): ApiResult<WanResponse<List<NetNavi>>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
                return (ApiResult.Success(response))
            }
        }
        return ApiResult.Error(null, result.message())
    }

    fun getKnowledgeNavi() = viewModelScope.launch {
        _knowledgeNavi.postValue(ApiResult.Loading())
        try {
            if (hasInternetConnection()) {
                val result = repo.getKnowledgeNavigation()
                _knowledgeNavi.postValue(handleKnowledgeResponse(result))
            } else {
                _knowledgeNavi.postValue(ApiResult.Error(null, "no network"))
            }
        } catch (e: Exception) {
            _knowledgeNavi.postValue(ApiResult.Error(null, e.message.toString()))
        }
    }

    private fun handleKnowledgeResponse(result: Response<WanResponse<List<KnowledgeNavi>>>): ApiResult<WanResponse<List<KnowledgeNavi>>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
                return (ApiResult.Success(response))
            }
        }
        return ApiResult.Error(null, result.message())
    }

    fun getKnowledgeNaviArticle(cid : Int) = viewModelScope.launch {
        _knowledgeNaviArticle.postValue(ApiResult.Loading())
        try {
            if (hasInternetConnection()) {
                val result = repo.getKnowledgeNaviArticle(pageIndex, cid)
                _knowledgeNaviArticle.postValue(handleKnowledgeNaviArticle(result))
            } else {
                _knowledgeNaviArticle.postValue(ApiResult.Error(null, "no network"))
            }
        } catch (e: Exception) {
            _knowledgeNaviArticle.postValue(ApiResult.Error(null, e.message.toString()))
        }
    }
    private fun handleKnowledgeNaviArticle(result: Response<WanResponse<WanArticlePage>>): ApiResult<WanResponse<WanArticlePage>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
                pageIndex++
                if (wanResponse != null) {
                    // 组合数据
                    wanResponse?.data0?.articles?.let { oldArticles ->
                        response.data0.articles.addAll(0, oldArticles)
                    }
                }
                wanResponse = response
                return (ApiResult.Success(response))
            }
        }
        return ApiResult.Error(null, result.message())
    }
}

