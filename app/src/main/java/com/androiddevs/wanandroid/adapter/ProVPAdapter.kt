package com.androiddevs.wanandroid.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.androiddevs.wanandroid.ui.fragment.ProjectChildFragment
import com.androiddevs.wanandroid.ui.fragment.ProjectFragment

/**
 * Created by stew on 8/5/22.
 * mail: stewforani@gmail.com
 */
class ProVPAdapter(context: Fragment, private val f: MutableList<Int>) :
    FragmentStateAdapter(context) {

    override fun getItemCount(): Int {
        return f.size
    }

    override fun createFragment(position: Int): Fragment {
        return ProjectChildFragment.newInstance(f[position], position)
    }
}