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
import kotlinx.android.synthetic.main.item_sys.view.tx_sys
import kotlin.math.abs

class KnowledgeNavLeftRvAdapter :
    ListAdapter<KnowledgeNavi, KnowledgeNavLeftRvAdapter.ViewHolder>(DifferCallBack()) {
    companion object {
        const val TAG = "KnowRvAdapter"
    }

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

    override fun submitList(list: List<KnowledgeNavi>?) {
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

    private var onItemClickListener: ((KnowledgeNavi, Int) -> Unit)? = null

    fun setOnItemClickListener(listener: (KnowledgeNavi, Int) -> Unit) {
        onItemClickListener = listener
    }
}
