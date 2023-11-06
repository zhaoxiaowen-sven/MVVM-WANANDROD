package com.androiddevs.wanandroid.ui.fragment.project

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.ProjectVPAdapter
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.models.project.ProjectCategory
import com.androiddevs.wanandroid.vm.ProjectViewModel
import com.google.android.material.tabs.TabLayoutMediator
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.android.synthetic.main.fragment_wan_project.errorView
import kotlinx.android.synthetic.main.fragment_wan_project.progressBar
import kotlinx.android.synthetic.main.fragment_wan_project.tabLayout
import kotlinx.android.synthetic.main.fragment_wan_project.viewPager
import kotlinx.coroutines.launch

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/25
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@AndroidEntryPoint
class ProjectFragment : Fragment(R.layout.fragment_wan_project) {

    val TAG = "ProjectFragment"

    private val viewModel: ProjectViewModel by viewModels()

    private var fragmentTitle: MutableList<String> = arrayListOf()
    private var fragmentCid: MutableList<Int> = arrayListOf()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpErrorView()
        setUpViewMode()
        viewModel.getProjectCategory()
    }

    private fun setUpViewMode() {
        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.CREATED) {
                viewModel.projectCategory.collect { result ->
                    when (result) {
                        is ApiResult.Loading -> {
                            hideErrorView()
                            showProgressBar()
                        }

                        is ApiResult.Success -> {
                            hideProgressBar()
                            hideErrorView()
                            result.let {
                                it.result?.data0?.let { list ->
                                    initTabLayout(list)
                                }
                            }
                        }

                        is ApiResult.Error -> {
                            hideProgressBar()
                            showErrorView()
                        }
                    }
                }
            }
        }
    }


    private fun initTabLayout(list: List<ProjectCategory>) {
        for (i in list.indices) {
            fragmentTitle.add((i + 1).toString() + "." + list[i].name)
            fragmentCid.add(list[i].id)
        }
        viewPager.adapter = ProjectVPAdapter(this, fragmentCid)
        viewPager.offscreenPageLimit = 5
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = fragmentTitle[position]
        }.attach()
    }

    private fun setUpErrorView() {
        errorView.setOnClickListener {
            viewModel.getProjectCategory()
        }
    }

    private fun hideProgressBar() {
        progressBar.visibility = View.INVISIBLE
    }

    private fun showProgressBar() {
        progressBar.visibility = View.VISIBLE
    }

    private fun showErrorView() {
        errorView.visibility = View.VISIBLE
    }

    private fun hideErrorView() {
        errorView.visibility = View.INVISIBLE
    }
}