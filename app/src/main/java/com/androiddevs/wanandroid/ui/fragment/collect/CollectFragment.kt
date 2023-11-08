package com.androiddevs.wanandroid.ui.fragment.collect

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.HomeListAdapter
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.ui.fragment.base.AbsPaginatedFragment
import com.androiddevs.wanandroid.vm.CollectViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.android.synthetic.main.fragment_wan_home.paginationProgressBar
import kotlinx.android.synthetic.main.fragment_wan_home.rvHome
import kotlinx.coroutines.launch

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/25
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */

@AndroidEntryPoint
class CollectFragment : AbsPaginatedFragment(R.layout.fragment_wan_home) {

    companion object {
        const val TAG = "HomeFragment"
    }

    private val viewModel: CollectViewModel by viewModels()

    private lateinit var rvAdapter: HomeListAdapter
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.i(TAG, "onViewCreated")
        setUpRecyclerView()
        rvAdapter.setOnItemClickListener { articleData,_,_ ->
            val bundle = Bundle().apply {
//                putSerializable("wanArticle", it)
                putSerializable("link", articleData.link)
            }
            findNavController().navigate(
                R.id.action_collectFragment_to_articleDetailFragment,
                bundle
            )
        }
        setUpViewModel()
        viewModel.getHomeArticles()
    }

    private fun setUpViewModel() {
        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
//                Log.i(TAG, "repeat ")
                viewModel.collectData.collect {
//                Log.i(TAG, "collect ")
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
                                Toast.makeText(
                                    activity,
                                    it.message,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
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
        viewModel.getHomeArticles()
    }

    override fun setUpLoadMoreView() {
        progressBar = paginationProgressBar
    }

    private fun setUpRecyclerView() {
        rvAdapter = HomeListAdapter()
//        Log.i("zxw", "rvAdapter = $rvAdapter")
        rvHome.apply {
            adapter = rvAdapter
            layoutManager = LinearLayoutManager(activity)
            addOnScrollListener(scrollListener)
        }
    }
}