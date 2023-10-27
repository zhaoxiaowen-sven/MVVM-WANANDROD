package com.androiddevs.wanandroid.repo

import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.api.WanApi
import com.androiddevs.wanandroid.api.WanApiFactory

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeRepo() {

    private val homeApi = WanApiFactory.create(WanApi::class.java)
}