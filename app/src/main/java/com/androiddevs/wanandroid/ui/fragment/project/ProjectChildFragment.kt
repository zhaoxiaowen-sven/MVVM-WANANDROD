package com.androiddevs.wanandroid.ui.fragment.project

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.ProjectChildListAdapter
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.ui.fragment.base.AbsPaginatedFragment
import com.androiddevs.wanandroid.vm.ProjectViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.android.synthetic.main.fragment_wan_project_child.paginationProgressBar
import kotlinx.android.synthetic.main.fragment_wan_project_child.rvList
import kotlinx.coroutines.launch

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/1
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@AndroidEntryPoint
class ProjectChildFragment constructor(private val curId: Int, private val pos: Int) :
    AbsPaginatedFragment(contentLayoutId = R.layout.fragment_wan_project_child) {

    constructor() : this(0, 0)

    private val viewModel: ProjectViewModel by viewModels()

    companion object {
        fun newInstance(cid: Int, pos: Int): ProjectChildFragment {
            return ProjectChildFragment(cid, pos)
        }
    }

    lateinit var rvAdapter: ProjectChildListAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpRecyclerView()
        rvAdapter.setOnItemClickListener {
            val bundle = Bundle().apply {
                putSerializable("wanArticle", it)
            }
            findNavController().navigate(
                R.id.action_projectFragment_to_articleDetailFragment,
                bundle
            )
        }
        setUpViewModel()
        viewModel.getProjectArticles(curId)
    }

    private fun setUpViewModel() {
        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.CREATED) {
                viewModel.projectArticle.collect {
                    when (it) {
                        is ApiResult.Success -> {
                            hideProgressBar()
                            it.result?.let { response ->
                                rvAdapter.submitList(response.data0.articles.toList())
                                isLastPage = response.data0.curPage == response.data0.pageCount
                            }
                        }

                        is ApiResult.Error -> {
                            hideProgressBar()

                        }

                        is ApiResult.Loading -> {
                            showProgressBar()
                        }
                    }
                }
            }
        }
    }

    override fun loadMore() {
        viewModel.getProjectArticles(curId)
    }

    override fun setUpLoadMoreView() {
        progressBar = paginationProgressBar
    }

    private fun setUpRecyclerView() {
        rvAdapter = ProjectChildListAdapter()
        rvList.apply {
            adapter = rvAdapter
            layoutManager = LinearLayoutManager(activity)
            addOnScrollListener(scrollListener)
        }
    }
}