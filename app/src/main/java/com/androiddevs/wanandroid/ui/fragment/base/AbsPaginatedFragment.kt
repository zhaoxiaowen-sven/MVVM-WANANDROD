package com.androiddevs.wanandroid.ui.fragment.base

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AbsListView
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/1
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
abstract class AbsPaginatedFragment(contentLayoutId: Int) : Fragment(contentLayoutId) {

    abstract fun loadMore()

    abstract fun setUpLoadMoreView()

    // 单页最大数目
    open val pageItemMax = 20

    var progressBar: ProgressBar? = null
    var isLastPage = false
    private var isLoading = false
    private var isScrolling = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpLoadMoreView()
    }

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
            val isTotalMoreThanVisible = totalItemCount >= pageItemMax // 这个是所有的数目么?

            val shouldPaginate = isNotLoadingAndNotAtLastPage
                    && isAtLastItem
                    && isNotAtBeginning
                    && isTotalMoreThanVisible
                    && isScrolling

//            Log.i("zxw", "totalItemCount = $totalItemCount, pageItemMax = $pageItemMax ")
//            Log.i(
//                "zxw",
//                "shouldPaginate = $shouldPaginate,isNotLoadingAndNotAtLastPage = $isNotLoadingAndNotAtLastPage, "
//                        + "isAtLastItem = $isAtLastItem" + "isNotAtBeginning = $isNotAtBeginning" + "isTotalMoreThanVisible = $isTotalMoreThanVisible" + "isScrolling = $isScrolling"
//            )
            if (shouldPaginate) {
                loadMore()
                isScrolling = false
            }
        }
    }

    fun hideProgressBar() {
        progressBar?.visibility = View.INVISIBLE
        isLoading = false
    }

    fun showProgressBar() {
        progressBar?.visibility = View.VISIBLE
        isLoading = true
    }

}