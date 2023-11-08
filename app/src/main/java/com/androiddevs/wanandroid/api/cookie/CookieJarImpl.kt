package com.androiddevs.wanandroid.api.cookie

import android.util.Log
import com.androiddevs.wanandroid.util.Constants
import com.androiddevs.wanandroid.util.Constants.USER_COOKIE
import com.androiddevs.wanandroid.util.Constants.USER_COOKIE_EXPIRES
import com.androiddevs.wanandroid.util.KV
import com.google.gson.Gson
import okhttp3.Cookie
import okhttp3.CookieJar
import okhttp3.HttpUrl


/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/7
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class CookieJarImpl : CookieJar {

    private val gson = Gson()

    override fun loadForRequest(url: HttpUrl): List<Cookie> {
        if (Constants.isLogin()) {
            val s = KV.getString(USER_COOKIE)
            if (s != null) {
                val l = gson.fromJson(s, CookieBean::class.java).list
                Log.d("OkHttp", "loadForRequest: $l")
                return l
            }
        }
        return arrayListOf()
    }

    override fun saveFromResponse(url: HttpUrl, cookies: List<Cookie>) {
        Log.d("OkHttp", "saveFromResponse: $cookies")

        if (!KV.getString(USER_COOKIE).isNullOrEmpty()) {
            Log.d("OkHttp", "saveFromResponse:2")
            return
        }

        for (item in cookies) {
            if (item.toString().contains("loginUserName")) {
                Log.d("OkHttp", "saveFromResponse:3")
                KV.put(USER_COOKIE, gson.toJson(CookieBean(list = cookies)))
                KV.put(USER_COOKIE_EXPIRES, item.expiresAt)
                break
            }
        }
    }
}