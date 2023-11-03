package com.androiddevs.wanandroid.hilt

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/3
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
interface MyRepository {
    suspend fun doNetworkCall()
}