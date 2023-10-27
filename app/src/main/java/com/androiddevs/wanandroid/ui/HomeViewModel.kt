package com.androiddevs.wanandroid.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.androiddevs.wanandroid.repo.HomeRepo

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeViewModel(private val homeRepo: HomeRepo) : ViewModel() {

    class HomeViewModelFactory(private val homeRepo: HomeRepo) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(homeRepo) as T
        }
    }

}