package com.androiddevs.wanandroid.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.models.navi.KnowledgeChild
import com.androiddevs.wanandroid.models.navi.KnowledgeNavi
import kotlinx.android.synthetic.main.item_sys_rv.view.flex_sys
import kotlinx.android.synthetic.main.item_sys_rv.view.tx_sys_rv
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
                .inflate(R.layout.item_sys_rv, parent, false)
        )
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.itemView.apply {
            tx_sys_rv.text = item.name
            flex_sys.removeAllViews()
            item.children.forEach { knowledgeChild->
                val layout = LayoutInflater.from(holder.itemView.context)
                    .inflate(R.layout.item_flex, null, false)
                val t = layout.findViewById<TextView>(R.id.tx_flex)
                t.text = knowledgeChild.name
                t.setOnClickListener {
                    onItemClickListener?.let {
                        it(knowledgeChild, position)
                    }
                }
                flex_sys.addView(layout)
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

    private var onItemClickListener: ((KnowledgeChild, Int) -> Unit)? = null

    fun setOnItemClickListener(listener: (KnowledgeChild, Int) -> Unit) {
        onItemClickListener = listener
    }
}
