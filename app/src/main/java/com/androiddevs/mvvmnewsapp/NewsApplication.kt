package com.androiddevs.mvvmnewsapp

import android.app.Application
import com.androiddevs.mvvmnewsapp.ui.NewsRepository
import com.androiddevs.mvvmnewsapp.db.ArticleDataBase

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/26
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class NewsApplication : Application() {

    val dataBase by lazy {
        ArticleDataBase(this)
    }

    val repository by lazy {
        NewsRepository(dataBase)
    }
}