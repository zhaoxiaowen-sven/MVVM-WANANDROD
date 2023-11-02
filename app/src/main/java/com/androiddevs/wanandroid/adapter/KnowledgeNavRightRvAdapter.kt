package com.androiddevs.wanandroid.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.models.navi.KnowledgeNavi
import com.androiddevs.wanandroid.models.navi.NetNavi
import kotlinx.android.synthetic.main.item_sys.view.tx_sys
import kotlin.math.abs

class KnowledgeNavRightRvAdapter :
    ListAdapter<KnowledgeNavi, KnowledgeNavRightRvAdapter.ViewHolder>(DifferCallBack()) {
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

    private var oldChosenPos: Int = -1

    class DifferCallBack : DiffUtil.ItemCallback<KnowledgeNavi>() {
        override fun areItemsTheSame(oldItem: KnowledgeNavi, newItem: KnowledgeNavi): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: KnowledgeNavi, newItem: KnowledgeNavi): Boolean {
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
            currentList[oldChosenPos].chosenState = false
            currentList[position].chosenState = true
            val diff = position - oldChosenPos
            if (diff > 0) {
                notifyItemRangeChanged(oldChosenPos, diff)
            } else {
                notifyItemRangeChanged(position, abs(diff))
            }
            oldChosenPos = position
        }
    }

    private var onItemClickListener: ((KnowledgeNavi, Int) -> Unit)? = null

    fun setOnItemClickListener(listener: (KnowledgeNavi, Int) -> Unit) {
        onItemClickListener = listener
    }
}
