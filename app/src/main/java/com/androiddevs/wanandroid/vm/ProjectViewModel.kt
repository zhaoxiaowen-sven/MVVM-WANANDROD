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
import com.androiddevs.wanandroid.models.project.ProjectCategory
import com.androiddevs.wanandroid.repo.ProjectRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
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
class ProjectViewModel @Inject constructor(val app: Application, private val repo: ProjectRepo) : BaseViewModel(app) {

//    class ProjectViewModelFactory(val app: Application, private val repo: ProjectRepo) :
//        ViewModelProvider.Factory {
//        @Suppress("UNCHECKED_CAST")
//        override fun <T : ViewModel> create(modelClass: Class<T>): T {
//            return ProjectViewModel(app, repo) as T
//        }
//    }
    // 分类数据
    private val _projectCategory = MutableStateFlow<ApiResult<WanResponse<List<ProjectCategory>>>>(ApiResult.Loading())
    val projectCategory: StateFlow<ApiResult<WanResponse<List<ProjectCategory>>>>
        get() = _projectCategory

    // 文章数据
    private val _projectArticle = MutableStateFlow<ApiResult<WanResponse<WanArticlePage>>>(ApiResult.Loading())
    val projectArticle: StateFlow<ApiResult<WanResponse<WanArticlePage>>>
        get() = _projectArticle


    private var wanResponse: WanResponse<WanArticlePage>? = null
    private var pageIndex = 0

     fun getProjectCategory() = viewModelScope.launch {
        _projectCategory.value = ApiResult.Loading()
        try {
            if (hasInternetConnection()) {
                val result = repo.getProjectCategory()
                _projectCategory.value = handleCategoryResponse(result)
            } else {
                _projectCategory.value = ApiResult.Error(null, "no network")
            }
        } catch (e: Exception) {
            _projectCategory.value = ApiResult.Error(null, e.message.toString())
        }
    }


    private fun handleCategoryResponse(result: Response<WanResponse<List<ProjectCategory>>>): ApiResult<WanResponse<List<ProjectCategory>>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
                return (ApiResult.Success(response))
            }
        }
        return ApiResult.Error(null, result.message())
    }

    fun getProjectArticles(id: Int) = viewModelScope.launch {
        _projectArticle.value = ApiResult.Loading()
        try {
            if (hasInternetConnection()) {
                val result = repo.getProjectArticles(id, pageIndex)
                _projectArticle.value = handleArticleResponse(result)
            } else {
                _projectArticle.value = ApiResult.Error(null, "no network")
            }
        } catch (e: Exception) {
            _projectArticle.value = ApiResult.Error(null, e.message.toString())
        }
    }

    private fun handleArticleResponse(result: Response<WanResponse<WanArticlePage>>): ApiResult<WanResponse<WanArticlePage>> {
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
                return (ApiResult.Success(wanResponse))
            }
        }
        return ApiResult.Error(null, result.message())
    }
}