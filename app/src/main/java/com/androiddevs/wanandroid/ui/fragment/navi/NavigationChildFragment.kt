package com.androiddevs.wanandroid.ui.fragment.navi

import androidx.fragment.app.Fragment
import com.androiddevs.mvvmnewsapp.R

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/2
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class NavigationChildFragment : Fragment(R.layout.fragment_wan_navigation) {
/*    private lateinit var leftAdapter: NavigationLeftRvAdapter
    private lateinit var rightAdapter: NavigationRightRvAdapter
    private lateinit var rightLayoutManager: LinearLayoutManager
    private lateinit var viewModel: NavigationViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpRecyclerView()
        viewModel = (parentFragment as NavigationMainFragment).viewModel

        viewModel.knowledgeCategory.observe(viewLifecycleOwner) { result ->
            when (result) {
                is ApiResult.Success -> {
                    result.result?.data0?.apply {
                        // 左边的导航取每个集合第一个数据
                        leftAdapter.submitList(this.toList())
                        // 右边的导航取每个集合第一个数据
                        Log.i("zxw", "this list = $this")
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

        viewModel.getNavigation()
    }

    private fun setUpRecyclerView() {
        leftAdapter = NavigationLeftRvAdapter().apply {
            setOnItemClickListener { _, i ->
                leftAdapter.setChosen(i)
                rightLayoutManager.scrollToPositionWithOffset(i, 0)
            }
        }
        leftRv.apply {
            adapter = leftAdapter
            layoutManager = LinearLayoutManager(activity)
        }

        rightAdapter = NavigationRightRvAdapter()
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
    }*/
}