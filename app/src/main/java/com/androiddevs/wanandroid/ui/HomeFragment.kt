package com.androiddevs.wanandroid.ui

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AbsListView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.HomeListAdapter
import com.androiddevs.wanandroid.api.ApiResult
import kotlinx.android.synthetic.main.fragment_breaking_news.paginationProgressBar
import kotlinx.android.synthetic.main.fragment_wan_home.rvHome

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/25
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeFragment : Fragment(R.layout.fragment_wan_home) {

    lateinit var viewModel: HomeViewModel
    lateinit var rvAdapter: HomeListAdapter
    val TAG = "HomeFragment"
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = (activity as HomeActivity).viewModel
        setUpRecyclerView()
        rvAdapter.setOnItemClickListener {
            val bundle = Bundle().apply {
                putSerializable("home_article", it)
            }
            findNavController().navigate(R.id.action_homeFragment_to_articleDetailFragment, bundle)
        }

        viewModel.homePageData.observe(viewLifecycleOwner, Observer {
            when (it) {
                is ApiResult.Success -> {
                    hideProgressBar()
                    it.result?.let { response ->
                        rvAdapter.submitList(response.data0.articleData)
                    }
                }

                is ApiResult.Error -> {
                    hideProgressBar()
                    it.message?.let { message ->
                        Log.e(TAG, "An error occured = $message")
                        Toast.makeText(activity, "An error occured  = $message", Toast.LENGTH_SHORT).show()
                    }
                }

                is ApiResult.Loading -> {
                    showProgressBar()
                }
            }

        })
    }

    private fun hideProgressBar() {
        paginationProgressBar.visibility = View.INVISIBLE
        isLoading = false
    }

    private fun showProgressBar() {
        paginationProgressBar.visibility = View.VISIBLE
        isLoading = true
    }

    var isLoading = false
    var isLastPage = false
    var isScrolling = false

    val scrollListener = object : RecyclerView.OnScrollListener() {
        override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
            super.onScrollStateChanged(recyclerView, newState)
            if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
                isScrolling = true
            }
        }

        override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
            super.onScrolled(recyclerView, dx, dy)

            val layoutManager = recyclerView.layoutManager as LinearLayoutManager
            val firstVisiblePos = layoutManager.findFirstVisibleItemPosition()
            val visibleCount = layoutManager.childCount
            val totalItemCount = layoutManager.itemCount

            val isNotLoadingAndNotAtLastPage = !isLoading && !isLastPage
            val isAtLastItem = firstVisiblePos + visibleCount >= totalItemCount
            val isNotAtBeginning = firstVisiblePos >= 0
            val isTotalMoreThanVisible = totalItemCount >= 20 // 这个是所有的数目么?

            val shouldPaginate = isNotLoadingAndNotAtLastPage
                    && isAtLastItem
                    && isNotAtBeginning
                    && isTotalMoreThanVisible
                    && isScrolling

            if (shouldPaginate) {
//                viewModel.getBreakingNews("us")
                isScrolling = false
            }
        }
    }

    private fun setUpRecyclerView() {
        rvAdapter = HomeListAdapter()
        rvHome.apply {
            adapter = rvAdapter
            layoutManager = LinearLayoutManager(activity)
            // FIXME:
            addOnScrollListener(this@HomeFragment.scrollListener)
        }
    }
}