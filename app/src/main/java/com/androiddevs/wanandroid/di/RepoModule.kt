package com.androiddevs.wanandroid.di

import com.androiddevs.wanandroid.api.CollectApi
import com.androiddevs.wanandroid.api.CollectArticleApi
import com.androiddevs.wanandroid.api.HomeApi
import com.androiddevs.wanandroid.api.LoginApi
import com.androiddevs.wanandroid.api.NaviApi
import com.androiddevs.wanandroid.api.ProjectApi
import com.androiddevs.wanandroid.repo.CollectArticleRepo
import com.androiddevs.wanandroid.repo.CollectRepo
import com.androiddevs.wanandroid.repo.HomeRepo
import com.androiddevs.wanandroid.repo.LoginRepo
import com.androiddevs.wanandroid.repo.NaviRepo
import com.androiddevs.wanandroid.repo.ProjectRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/3
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@Module
@InstallIn(ViewModelComponent::class)
object RepoModule {

    @Provides
    @ViewModelScoped
    fun provideHomeRepo(api: HomeApi): HomeRepo {
        return HomeRepo(api)
    }

    @Provides
    @ViewModelScoped
    fun provideNaviRepo(api: NaviApi): NaviRepo {
        return NaviRepo(api)
    }

    @Provides
    @ViewModelScoped
    fun provideProjectRepo(api: ProjectApi): ProjectRepo {
        return ProjectRepo(api)
    }

    @Provides
    @ViewModelScoped
    fun provideLoginRepo(api: LoginApi): LoginRepo {
        return LoginRepo(api)
    }

    @Provides
    @ViewModelScoped
    fun provideCollectRepo(api: CollectApi): CollectRepo {
        return CollectRepo(api)
    }

    @Provides
    @ViewModelScoped
    fun provideCollectArticleRepo(api: CollectArticleApi): CollectArticleRepo {
        return CollectArticleRepo(api)
    }
}