package com.androiddevs.wanandroid.models.article

import com.google.gson.annotations.SerializedName

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
data class WanResponse<out T>(
    @SerializedName("data")
    val data0: T,
    val errorCode: Int,
    val errorMsg: String
)