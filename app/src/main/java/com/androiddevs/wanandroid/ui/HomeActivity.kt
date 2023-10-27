package com.androiddevs.wanandroid.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.repo.HomeRepo
import kotlinx.android.synthetic.main.activity_home.homeNavHostFragment
import kotlinx.android.synthetic.main.activity_news.bottomNavigationView

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeActivity : AppCompatActivity() {

    val viewModel: HomeViewModel by viewModels {
        HomeViewModel.HomeViewModelFactory(homeRepo = HomeRepo())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        bottomNavigationView.setupWithNavController(homeNavHostFragment.findNavController())
    }
}