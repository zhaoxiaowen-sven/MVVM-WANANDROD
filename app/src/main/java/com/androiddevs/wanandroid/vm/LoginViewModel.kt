package com.androiddevs.wanandroid.vm

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.models.article.WanResponse
import com.androiddevs.wanandroid.models.login.LoginBean
import com.androiddevs.wanandroid.repo.LoginRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Response
import javax.inject.Inject

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/7
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@HiltViewModel
class LoginViewModel @Inject constructor(val app: Application, private val repo: LoginRepo) :
    BaseViewModel(app) {

    private val _loginData =
        MutableStateFlow<ApiResult<WanResponse<LoginBean>>>(ApiResult.Success(null, ApiResult.INIT))
    val loginData: StateFlow<ApiResult<WanResponse<LoginBean>>>
        get() = _loginData


    fun login(userName: String, password: String) {
        viewModelScope.launch {
            _loginData.value = ApiResult.Loading()
            try {
                if (hasInternetConnection()) {
                    val result = repo.login(userName, password)
                    _loginData.value = handleHomeResponse(result)
                } else {
                    _loginData.value = ApiResult.Error(null, "no network")
                }
            } catch (e: Exception) {
                _loginData.value = ApiResult.Error(null, e.message.toString())
            }
        }
    }

    private fun handleHomeResponse(result: Response<WanResponse<LoginBean>>): ApiResult<WanResponse<LoginBean>> {
        if (result.isSuccessful) {
            result.body()?.let { response ->
                if (response.errorCode == 0) {
                    return (ApiResult.Success(response))
                } else {
                    ApiResult.Error(null, response.errorMsg)
                }
            }
        }
        return ApiResult.Error(null, result.message())
    }
}