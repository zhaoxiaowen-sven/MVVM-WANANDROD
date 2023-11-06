package com.androiddevs.wanandroid.adapter

import android.annotation.SuppressLint
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.models.navi.NetNavi
import kotlinx.android.synthetic.main.item_sys.view.tx_sys
import kotlin.math.abs

class NavigationLeftRvAdapter :
    ListAdapter<NetNavi, NavigationLeftRvAdapter.ViewHolder>(DifferCallBack()) {
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

    private var oldChosenPos: Int = -1

    class DifferCallBack : DiffUtil.ItemCallback<NetNavi>() {
        override fun areItemsTheSame(oldItem: NetNavi, newItem: NetNavi): Boolean {
            return oldItem.cid == newItem.cid
        }

        override fun areContentsTheSame(oldItem: NetNavi, newItem: NetNavi): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_sys, parent, false)
        )
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.itemView.apply {
            //初始化
//            if (position == 0) {
//                if (oldChosenPos == -1) {
//                    oldChosenPos = 0
//                    item.chosenState = true
//                }
//            }
            tx_sys.text = item.name
            if (item.chosenState) {
                tx_sys.background = resources.getDrawable(R.drawable.shape_10dp_grey, null)
            } else {
                tx_sys.background = resources.getDrawable(R.drawable.shape_10dp_white, null)
            }
            setOnClickListener {
                onItemClickListener?.let {
                    it(item, position)
                }
            }
        }
    }

    override fun submitList(list: List<NetNavi>?) {
        if (oldChosenPos == -1) {
            list?.forEach {
                it.chosenState = false
            }
            list?.get(0)?.apply {
                chosenState = true
                oldChosenPos = 0
                onItemClickListener?.let {
                    it(this, 0)
                }
            }
        }
        super.submitList(list)
    }

    fun setChosen(position: Int) {
//        Log.i("zxw", "position = $position && oldChosenPos = $oldChosenPos")
        if (position >= 0 && oldChosenPos >= 0 && oldChosenPos != position) {
            currentList[oldChosenPos].chosenState = false
            currentList[position].chosenState = true
            val diff = position - oldChosenPos
            if (diff > 0) {
                notifyItemRangeChanged(oldChosenPos, diff + 1)
            } else {
                notifyItemRangeChanged(position, abs(diff) + 1)
            }
            oldChosenPos = position
        }
    }

    private var onItemClickListener: ((NetNavi, Int) -> Unit)? = null

    fun setOnItemClickListener(listener: (NetNavi, Int) -> Unit) {
        onItemClickListener = listener
    }
}
