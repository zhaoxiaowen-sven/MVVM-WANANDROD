package com.androiddevs.wanandroid.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.models.home.Article
import com.androiddevs.wanandroid.models.home.ArticleData

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeListAdapter : ListAdapter<ArticleData, HomeListAdapter.ViewHolder>(DifferCallBack()) {

    class ViewHolder(itemView :  View) : RecyclerView.ViewHolder(itemView)

    class DifferCallBack : DiffUtil.ItemCallback<ArticleData>() {
        override fun areItemsTheSame(oldItem: ArticleData, newItem: ArticleData): Boolean {
            return oldItem.link == newItem.link
        }

        override fun areContentsTheSame(oldItem: ArticleData, newItem: ArticleData): Boolean {
            return oldItem == newItem
        }

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_article_preview, parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val articleData =  getItem(position)
        
        holder.itemView.apply {
            // FIXME: 填充数据
            setOnClickListener {
                onItemClickListener?.let {
                    it(articleData)
                }
            }
        }
    }

    private var onItemClickListener:((ArticleData) ->Unit)? = null

    fun setOnItemClickListener(listener :(ArticleData) ->Unit) {
        onItemClickListener = listener
    }
}