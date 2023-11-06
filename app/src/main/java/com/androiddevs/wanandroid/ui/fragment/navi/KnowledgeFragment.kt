package com.androiddevs.wanandroid.ui.fragment.navi

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AbsListView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.KnowledgeNavLeftRvAdapter
import com.androiddevs.wanandroid.adapter.KnowledgeNavRightRvAdapter
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.vm.NavigationViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.android.synthetic.main.fragment_wan_netnavigation.leftRv
import kotlinx.android.synthetic.main.fragment_wan_netnavigation.rightRv
import kotlinx.coroutines.launch

class KnowledgeFragment : Fragment(R.layout.fragment_wan_netnavigation) {

    private lateinit var leftAdapter: KnowledgeNavLeftRvAdapter
    private lateinit var rightAdapter: KnowledgeNavRightRvAdapter
    private lateinit var rightLayoutManager: LinearLayoutManager
    private lateinit var viewModel: NavigationViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpRecyclerView()
        viewModel = (parentFragment as NavigationMainFragment).viewModel
        setUpViewModel()
        viewModel.getKnowledgeNavi()
    }

    private fun setUpViewModel() {
        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.CREATED) {
                viewModel.knowledgeNavi.collect { result ->
                    when (result) {
                        is ApiResult.Success -> {
                            result.result?.data0?.apply {
                                leftAdapter.submitList(this.toList())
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
        leftAdapter = KnowledgeNavLeftRvAdapter().apply {
            setOnItemClickListener { _, i ->
                leftAdapter.setChosen(i)
                rightLayoutManager.scrollToPositionWithOffset(i, 0)
            }
        }
        leftRv.apply {
            adapter = leftAdapter
            layoutManager = LinearLayoutManager(activity)
        }

        rightAdapter = KnowledgeNavRightRvAdapter().apply {
            setOnItemClickListener { knowledgeNavi, i ->
                val bundle = Bundle().apply {
                    putSerializable("knowledgeNavArticle", knowledgeNavi)
                }
                findNavController().navigate(
                    R.id.action_navigationMainFragment_to_knowledgeSiteFragment,
                    bundle
                )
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
                    if (newState == AbsListView.OnScrollListener.SCROLL_STATE_IDLE) {
                        rightLayoutManager.findFirstVisibleItemPosition().apply {
                            leftRv.smoothScrollToPosition(this)
                            leftAdapter.setChosen(this)
                        }
                    }
                }
            })
        }
    }

}
