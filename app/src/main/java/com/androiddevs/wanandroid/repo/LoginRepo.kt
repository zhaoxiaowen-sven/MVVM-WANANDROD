package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.LoginApi
import com.androiddevs.wanandroid.util.Constants
import com.androiddevs.wanandroid.util.KV

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/7
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class LoginRepo(private val api: LoginApi) {
    suspend fun login(userName: String, password: String) = api.login(userName, password)
}