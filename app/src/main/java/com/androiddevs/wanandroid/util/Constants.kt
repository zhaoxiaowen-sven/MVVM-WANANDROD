package com.androiddevs.wanandroid.util

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
object Constants {
    const val WAN_URL = "https://www.wanandroid.com"

    //kv
    const val USER_NAME: String = "user_name"
    const val USER_COOKIE: String = "user_cookie"
    const val USER_COOKIE_EXPIRES: String = "user_cookie_expires"

    fun isLogin() : Boolean {
        val expires = KV.getLong(USER_COOKIE_EXPIRES, 0)
        return if (expires < System.currentTimeMillis()) {
            KV.put(USER_NAME, "")
            KV.put(USER_COOKIE, "")
            return false
        } else {
            !KV.getString(USER_NAME).isNullOrBlank()
        }
    }
}