package com.androiddevs.mvvmnewsapp.di

import android.content.Context
import com.androiddevs.mvvmnewsapp.api.NewsAPI
import com.androiddevs.mvvmnewsapp.api.RetrofitInstance
import com.androiddevs.mvvmnewsapp.db.ArticleDao
import com.androiddevs.mvvmnewsapp.db.ArticleDataBase
import com.androiddevs.mvvmnewsapp.ui.NewsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/3
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDataBase(@ApplicationContext appContext: Context): ArticleDataBase {
        return ArticleDataBase(appContext)
    }

    @Provides
    fun provideDao(dataBase: ArticleDataBase): ArticleDao {
        return dataBase.getArticleDao()
    }

    @Provides
    @Singleton
    fun providerMyApi(): NewsAPI {
        return RetrofitInstance.api
    }

    @Provides
    @Singleton
    fun provideNewRepo(dao: ArticleDao, api: NewsAPI): NewsRepository {
        return NewsRepository(dao, api)
    }
}