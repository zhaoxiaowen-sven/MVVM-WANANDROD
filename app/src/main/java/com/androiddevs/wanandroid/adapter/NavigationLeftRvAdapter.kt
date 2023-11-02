package com.androiddevs.wanandroid.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.models.navi.Navi
import com.androiddevs.wanandroid.models.navi.NaviIndex
import kotlinx.android.synthetic.main.item_sys.view.tx_sys

class NavigationLeftRvAdapter :
    ListAdapter<Navi, NavigationLeftRvAdapter.ViewHolder>(DifferCallBack()) {
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

    private var oldChosenPos: Int = -1

    class DifferCallBack : DiffUtil.ItemCallback<Navi>() {
        override fun areItemsTheSame(oldItem: Navi, newItem: Navi): Boolean {
            return oldItem.cid == newItem.cid
        }

        override fun areContentsTheSame(oldItem: Navi, newItem: Navi): Boolean {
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
            if (position == 0) {
                if (oldChosenPos == -1) {
                    oldChosenPos = 0
                    item.chosenState = true
                }
            }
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

    fun setChosen(position: Int) {
        if (oldChosenPos != position) {
//            currentList[oldChosenPos].chosenState = false
//            currentList[position].chosenState = true
            currentList.forEach {
                it.chosenState = false
            }
            currentList[position].chosenState = true
//            notifyItemChanged(position)
//            notifyItemChanged(oldChosenPos)
            oldChosenPos = position
            notifyDataSetChanged()
        }
    }

    private var onItemClickListener: ((Navi, Int) -> Unit)? = null

    fun setOnItemClickListener(listener: (Navi, Int) -> Unit) {
        onItemClickListener = listener
    }
}
