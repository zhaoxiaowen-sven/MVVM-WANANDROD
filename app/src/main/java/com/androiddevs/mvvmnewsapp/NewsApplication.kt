package com.androiddevs.mvvmnewsapp

import android.app.Application
import com.androiddevs.mvvmnewsapp.ui.NewsRepository
import com.androiddevs.mvvmnewsapp.db.ArticleDataBase
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/26
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@HiltAndroidApp
class NewsApplication : Application() {

//    @Inject
//    lateinit var dataBase: ArticleDataBase
//    val dataBase by lazy {
//        ArticleDataBase(this)
//    }
////    @Inject
////    lateinit var repository: NewsRepository
//    val repository by lazy {
//        NewsRepository(dataBase)
//    }
}