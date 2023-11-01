package com.androiddevs.wanandroid.ui.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.ProVPAdapter
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.models.project.ProjectCategory
import com.androiddevs.wanandroid.repo.ProjectRepo
import com.androiddevs.wanandroid.vm.ProjectViewModel
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.android.synthetic.main.fragment_wan_project.errorView
import kotlinx.android.synthetic.main.fragment_wan_project.progressBar
import kotlinx.android.synthetic.main.fragment_wan_project.projectTabs
import kotlinx.android.synthetic.main.fragment_wan_project.projectVp

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/25
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class ProjectFragment : Fragment(R.layout.fragment_wan_project) {

    val TAG = "ProjectFragment"

    private val viewModel: ProjectViewModel by viewModels {
         ProjectViewModel.ProjectViewModelFactory(app = activity?.application!!, repo = ProjectRepo())
    }

    private var fragmentTitle: MutableList<String> = arrayListOf()
    private var fragmentCid: MutableList<Int> = arrayListOf()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.projectCategory.observe(viewLifecycleOwner) { result ->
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

        viewModel.getProjectCategory()
    }

    private fun initTabLayout(list: List<ProjectCategory>) {
        for (i in list.indices) {
            fragmentTitle.add((i + 1).toString() + "." + list[i].name)
            fragmentCid.add(list[i].id)
        }
        projectVp.adapter = ProVPAdapter(this, fragmentCid)
        projectVp.offscreenPageLimit = 5
        TabLayoutMediator(projectTabs, projectVp, true, false) { tab, position ->
            tab.text = fragmentTitle[position]
        }.attach()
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