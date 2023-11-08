package com.androiddevs.wanandroid.ui.fragment.navi

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.adapter.HomeListAdapter
import com.androiddevs.wanandroid.api.ApiResult
import com.androiddevs.wanandroid.ui.fragment.base.AbsPaginatedFragment
import com.androiddevs.wanandroid.vm.NavigationViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.android.synthetic.main.fragment_wan_knowagenavi_artcile.paginationProgressBar
import kotlinx.android.synthetic.main.fragment_wan_knowagenavi_artcile.rv
import kotlinx.coroutines.launch

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/25
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
@AndroidEntryPoint
class KnowledgeArticleListFragment
    : AbsPaginatedFragment(R.layout.fragment_wan_knowagenavi_artcile) {
    companion object {
        const val TAG = "KnowledgeSiteFragment"
    }

    val viewModel: NavigationViewModel by viewModels()

    private lateinit var rvAdapter: HomeListAdapter
    var cid: Int = 0

    private val args: KnowledgeArticleListFragmentArgs by navArgs()

//    private lateinit var viewModel: NavigationViewModel
    override fun loadMore() {
        viewModel.getKnowledgeNaviArticle(cid)
    }

    override fun setUpLoadMoreView() {
        progressBar = paginationProgressBar
        setUpRecyclerView()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpRecyclerView()
//        viewModel = (parentFragment as NavigationMainFragment).viewModel
        val knowledgeNavArticle = args.knowledgeNavArticle
        cid = knowledgeNavArticle.id
        rvAdapter.setOnItemClickListener { article, _,_ ->
            val bundle = Bundle().apply {
                putSerializable("wanArticle", article)
            }
            findNavController().navigate(
                R.id.action_knowledgeSiteFragment_to_articleDetailFragment,
                bundle
            )
        }
        setUpViewModel()
        viewModel.getKnowledgeNaviArticle(cid)
    }

    private fun setUpViewModel() {
        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.CREATED) {
                viewModel.knowledgeNaviArticle.collect{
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
                }
            }
        }
    }

    private fun setUpRecyclerView() {
        rvAdapter = HomeListAdapter()
        rv.apply {
            adapter = rvAdapter
            layoutManager = LinearLayoutManager(activity)
            addOnScrollListener(scrollListener)
        }
    }
}