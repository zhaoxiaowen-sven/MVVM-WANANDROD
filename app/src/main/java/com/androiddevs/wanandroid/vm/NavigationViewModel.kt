package com.androiddevs.wanandroid.vm

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.article.WanArticlePage
import com.androiddevs.wanandroid.models.article.Article
import com.androiddevs.wanandroid.models.knowledge.KnowledgeCategory
import com.androiddevs.wanandroid.models.navi.Navi
import com.androiddevs.wanandroid.repo.NavigationRepo
import kotlinx.coroutines.launch
import retrofit2.Response

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/1
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class NavigationViewModel(val app: Application, private val repo: NavigationRepo) : BaseViewModel(app) {

    class Factory(val app: Application, private val repo: NavigationRepo) :
        ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return NavigationViewModel(app, repo) as T
        }
    }
    // 分类数据
    private val _navigationCategory = MutableLiveData<ApiResult<WanResponse<List<Navi>>>>()
    val navigationCategory: LiveData<ApiResult<WanResponse<List<Navi>>>>
        get() = _navigationCategory

    // 文章数据
    private val _knowledgeCategory = MutableLiveData<ApiResult<WanResponse<KnowledgeCategory>>>()
    val knowledgeCategory: LiveData<ApiResult<WanResponse<KnowledgeCategory>>>
        get() = _knowledgeCategory
    private var wanResponse: WanResponse<WanArticlePage>? = null
    private var pageIndex = 0

     fun getNavigation() = viewModelScope.launch {
        _navigationCategory.postValue(ApiResult.Loading())
        try {
            if (hasInternetConnection()) {
                val result = repo.getNavigation()
                _navigationCategory.postValue(handleCategoryResponse(result))
            } else {
                _navigationCategory.postValue(ApiResult.Error(null, "no network"))
            }
        } catch (e: Exception) {
            _navigationCategory.postValue(ApiResult.Error(null, e.message.toString()))
        }
    }


    private fun handleCategoryResponse(result: Response<WanResponse<List<Navi>>>): ApiResult<WanResponse<List<Navi>>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
                return (ApiResult.Success(response))
            }
        }
        return ApiResult.Error(null, result.message())
    }

    fun getProjectArticles(id: Int) = viewModelScope.launch {
        _knowledgeCategory.postValue(ApiResult.Loading())
        try {
            if (hasInternetConnection()) {
                val result = repo.getKnowledgeCategory()
                _knowledgeCategory.postValue(handleKnowledgeResponse(result))
            } else {
                _knowledgeCategory.postValue(ApiResult.Error(null, "no network"))
            }
        } catch (e: Exception) {
            _knowledgeCategory.postValue(ApiResult.Error(null, e.message.toString()))
        }
    }

    private fun handleKnowledgeResponse(result: Response<WanResponse<KnowledgeCategory>>): ApiResult<WanResponse<KnowledgeCategory>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
//                pageIndex++
//                if (wanResponse != null) {
//                    // 组合数据
//                    wanResponse?.data0?.articleData?.let { oldArticles ->
//                        response.data0.articleData.addAll(0, oldArticles)
//                    }
//                }
//                wanResponse = response
                return (ApiResult.Success(response))
            }
        }
        return ApiResult.Error(null, result.message())
    }
}