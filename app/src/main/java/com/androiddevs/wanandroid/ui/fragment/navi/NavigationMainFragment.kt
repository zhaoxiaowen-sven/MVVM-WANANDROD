package com.androiddevs.wanandroid.ui.fragment.navi

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.NavigationVPAdapter
import com.androiddevs.wanandroid.repo.NavigationRepo
import com.androiddevs.wanandroid.vm.NavigationViewModel
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.android.synthetic.main.fragment_wan_project.tabLayout
import kotlinx.android.synthetic.main.fragment_wan_project.viewPager

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/2
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class NavigationMainFragment : Fragment(R.layout.fragment_wan_navigation) {

    val viewModel: NavigationViewModel by viewModels {
        NavigationViewModel.Factory(app = activity?.application!!, repo = NavigationRepo())
    }

    lateinit var l: MutableList<String>
    lateinit var f: MutableList<Fragment>

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        l = arrayListOf("导航", "体系")
        f = arrayListOf(NetSiteNaviFragment(), KnowledgeFragment())
        viewPager.adapter = NavigationVPAdapter(this, f)
        viewPager.offscreenPageLimit = 2
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = l[position]
        }.attach()
    }
}