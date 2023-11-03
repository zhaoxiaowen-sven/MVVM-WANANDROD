package com.androiddevs.wanandroid.di

import com.androiddevs.wanandroid.api.HomeApi
import com.androiddevs.wanandroid.api.NaviApi
import com.androiddevs.wanandroid.api.ProjectApi
import com.androiddevs.wanandroid.api.WanApiFactory
import com.androiddevs.wanandroid.repo.HomeRepo
import com.androiddevs.wanandroid.repo.NaviRepo
import com.androiddevs.wanandroid.repo.ProjectRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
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
}