package com.androiddevs.wanandroid.ui.fragment.navi

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AbsListView.OnScrollListener
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.NavigationLeftRvAdapter
import com.androiddevs.wanandroid.adapter.NavigationRightRvAdapter
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.vm.NavigationViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.android.synthetic.main.fragment_wan_netnavigation.leftRv
import kotlinx.android.synthetic.main.fragment_wan_netnavigation.rightRv
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NetSiteNaviFragment : Fragment(R.layout.fragment_wan_netnavigation) {

    private lateinit var leftAdapter: NavigationLeftRvAdapter
    private lateinit var rightAdapter: NavigationRightRvAdapter
    private lateinit var rightLayoutManager: LinearLayoutManager
    private lateinit var viewModel: NavigationViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpRecyclerView()
        setUpViewModel()
        viewModel.getNetSiteNavi()
    }

    private fun setUpViewModel() {
        viewModel = (parentFragment as NavigationMainFragment).viewModel
        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.netNavi.collect { result->
                    when (result) {
                        is ApiResult.Success -> {
                            result.result?.data0?.apply {
                                // 左边的导航取每个集合第一个数据
                                leftAdapter.submitList(this.toList())
                                // 右边的导航取每个集合第一个数据
                                rightAdapter.submitList(this.toList())
                            }
                        }

                        is ApiResult.Error -> {
                            Toast.makeText(activity, "${result.message}", Toast.LENGTH_SHORT).show()
                        }

                        is ApiResult.Loading -> {

                        }
                    }
                }
            }
        }
    }

    private fun setUpRecyclerView() {
        leftAdapter = NavigationLeftRvAdapter().apply {
            setOnItemClickListener { _, i ->
                leftAdapter.setChosen(i)
                rightLayoutManager.scrollToPositionWithOffset(i, 0)
            }
        }
//        Log.i("zxw", "leftAdapter = $leftAdapter")
        leftRv.apply {
            adapter = leftAdapter
            layoutManager = LinearLayoutManager(activity)
        }

        rightAdapter = NavigationRightRvAdapter().apply {
            setOnItemClickListener {
                val bundle = Bundle().apply {
                    putSerializable("wanArticle", it)
                }
                findNavController().navigate(R.id.action_navigationMainFragment_to_articleDetailFragment, bundle)
            }
        }
        rightRv.apply {
            adapter = rightAdapter
            layoutManager = LinearLayoutManager(activity).also {
                rightLayoutManager = it
            }
            addOnScrollListener(object : RecyclerView.OnScrollListener() {
                override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                    super.onScrollStateChanged(recyclerView, newState)
                    if (newState == OnScrollListener.SCROLL_STATE_IDLE) {
                        rightLayoutManager.findFirstVisibleItemPosition().apply {
//                            Log.i("zxw", "leftAdapter = addOnScrollListener ")
                            leftRv.smoothScrollToPosition(this)
                            leftAdapter.setChosen(this)
                        }
                    }
                }
            })
        }
    }
}
