package com.androiddevs.wanandroid.hilt

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.androiddevs.wanandroid.repo.HomeRepo
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/3
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@AndroidEntryPoint
class MyService : Service() {

    @Inject
    lateinit var repository: MyRepository

    override fun onBind(intent: Intent?): IBinder? {
       return null
    }
}