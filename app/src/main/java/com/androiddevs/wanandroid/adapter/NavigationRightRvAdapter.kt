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
import com.androiddevs.wanandroid.models.article.Article
import com.androiddevs.wanandroid.models.navi.Navi
import com.androiddevs.wanandroid.models.navi.NaviContent
import kotlinx.android.synthetic.main.item_sys_rv.view.flex_sys
import kotlinx.android.synthetic.main.item_sys_rv.view.tx_sys_rv

class NavigationRightRvAdapter :
    ListAdapter<Navi, NavigationRightRvAdapter.ViewHolder>(DifferCallBack()) {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

    class DifferCallBack : DiffUtil.ItemCallback<Navi>() {
        override fun areItemsTheSame(oldItem: Navi, newItem: Navi): Boolean {
            return oldItem.cid == newItem.cid
        }

        override fun areContentsTheSame(oldItem: Navi, newItem: Navi): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.item_sys_rv, parent, false)
        )
    }

    @SuppressLint("InflateParams")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.itemView.apply {
            tx_sys_rv.text = item.name
            flex_sys.removeAllViews()
            item.articles.forEach { articleData->
                val layout = LayoutInflater.from(holder.itemView.context)
                    .inflate(R.layout.item_flex, null, false)
                val t = layout.findViewById<TextView>(R.id.tx_flex)
                t.text = articleData.title
                t.setOnClickListener {
                    onItemClickListener?.let {
                        it(articleData)
                    }
                }
                flex_sys.addView(layout)
            }
        }
    }

    private var onItemClickListener: ((Article) -> Unit)? = null

    fun setOnItemClickListener(listener: (Article) -> Unit) {
        onItemClickListener = listener
    }

}
