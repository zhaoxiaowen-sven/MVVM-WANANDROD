package com.androiddevs.wanandroid.di

import com.androiddevs.wanandroid.api.CollectApi
import com.androiddevs.wanandroid.api.CollectArticleApi
import com.androiddevs.wanandroid.api.HomeApi
import com.androiddevs.wanandroid.api.LoginApi
import com.androiddevs.wanandroid.api.NaviApi
import com.androiddevs.wanandroid.api.ProjectApi
import com.androiddevs.wanandroid.api.cookie.WanApiFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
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
object WanApiModule {

    @Provides
    @Singleton
    fun provideHomeApi() : HomeApi{
        return WanApiFactory.create(HomeApi::class.java)
    }

//    @Provides
//    @ViewModelScoped
//    fun provideHomeRepo(api: HomeApi) : HomeRepo {
//        return HomeRepo(api)
//    }

    @Provides
    @Singleton
    fun provideNaviApi() : NaviApi{
        return WanApiFactory.create(NaviApi::class.java)
    }
//
//    @Provides
//    @ViewModelScoped
//    fun provideNaviRepo(api: NaviApi) : NaviRepo {
//        return NaviRepo(api)
//    }

    @Provides
    @Singleton
    fun provideProjectApi() : ProjectApi{
        return WanApiFactory.create(ProjectApi::class.java)
    }

//    @Provides
//    @ViewModelScoped
//    fun provideProjectRepo(api: ProjectApi) : ProjectRepo {
//        return ProjectRepo(api)
//    }

    @Provides
    @Singleton
    fun provideLoginApi() : LoginApi{
        return WanApiFactory.create(LoginApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCollectApi() : CollectApi{
        return WanApiFactory.create(CollectApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCollectArticleApi() : CollectArticleApi{
        return WanApiFactory.create(CollectArticleApi::class.java)
    }
}