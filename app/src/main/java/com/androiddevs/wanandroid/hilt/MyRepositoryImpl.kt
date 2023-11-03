package com.androiddevs.wanandroid.hilt

import android.app.Application
import android.util.Log
import com.androiddevs.mvvmnewsapp.R
import javax.inject.Inject

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/3
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class MyRepositoryImpl @Inject constructor(
    private val api: MyApi,
    private val appContext: Application
): MyRepository {

    init {
        val appName = appContext.getString(R.string.app_name)
        Log.i("zxw", "Hello from the repository. The app name is $appName")

    }

    override suspend fun doNetworkCall() {

    }
}