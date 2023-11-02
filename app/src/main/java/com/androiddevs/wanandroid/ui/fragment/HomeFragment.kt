package com.androiddevs.wanandroid.ui.fragment

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.HomeListAdapter
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.repo.HomeRepo
import com.androiddevs.wanandroid.ui.fragment.base.AbsPaginatedFragment
import com.androiddevs.wanandroid.vm.HomeViewModel
import kotlinx.android.synthetic.main.fragment_wan_home.paginationProgressBar
import kotlinx.android.synthetic.main.fragment_wan_home.rvHome

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/25
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeFragment : AbsPaginatedFragment(R.layout.fragment_wan_home) {

    val TAG = "HomeFragment"
    private val viewModel: HomeViewModel by viewModels {
        HomeViewModel.HomeViewModelFactory(app = activity?.application!!, homeRepo = HomeRepo())
    }
    lateinit var rvAdapter: HomeListAdapter
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpRecyclerView()
        rvAdapter.setOnItemClickListener {
            val bundle = Bundle().apply {
                putSerializable("wanArticle", it)
            }
            findNavController().navigate(R.id.action_homeFragment_to_articleDetailFragment, bundle)
        }

        viewModel.homePageData.observe(viewLifecycleOwner, Observer {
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
                    it.message?.let { message ->
                        Log.e(TAG, "An error occured = $message")
                        Toast.makeText(activity, "An error occured  = $message", Toast.LENGTH_SHORT)
                            .show()
                    }
                }

                is ApiResult.Loading -> {
                    showProgressBar()
                }
            }

        })
    }

    override fun loadMore() {
        viewModel.getHomeArticles()
    }

    override fun setUpLoadMoreView() {
        progressBar = paginationProgressBar
    }

    private fun setUpRecyclerView() {
        rvAdapter = HomeListAdapter()
        rvHome.apply {
            adapter = rvAdapter
            layoutManager = LinearLayoutManager(activity)
            addOnScrollListener(scrollListener)
        }
    }
}