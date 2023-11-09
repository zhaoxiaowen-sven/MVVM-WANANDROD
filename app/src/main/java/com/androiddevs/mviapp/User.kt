package com.androiddevs.mviapp

import com.squareup.moshi.Json

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/9
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
data class User(
    @Json(name = "id")
    val id: Int = 0,
    @Json(name = "name")
    val name: String = "",
    @Json(name = "email")
    val email: String = "",
    @Json(name = "avatar")
    val avatar: String = ""
)