package com.androiddevs.wanandroid.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.models.article.ArticleData
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.item_pro_rv.view.desc
import kotlinx.android.synthetic.main.item_pro_rv.view.name
import kotlinx.android.synthetic.main.item_pro_rv.view.rimg
import kotlinx.android.synthetic.main.item_pro_rv.view.time
import kotlinx.android.synthetic.main.item_pro_rv.view.title

class ProjectListAdapter :
    ListAdapter<ArticleData, ProjectListAdapter.ViewHolder>(DifferCallBack()) {
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

    class DifferCallBack : DiffUtil.ItemCallback<ArticleData>() {
        override fun areItemsTheSame(oldItem: ArticleData, newItem: ArticleData): Boolean {
            return oldItem.link == newItem.link
        }

        override fun areContentsTheSame(oldItem: ArticleData, newItem: ArticleData): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_pro_rv, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val articleData = getItem(position)
        holder.itemView.apply {
            desc.text = articleData.desc
            title.text = articleData.title
            time.text = articleData.niceDate
            rimg.let {
                Glide.with(it).load(articleData.envelopePic).into(it)
            }
            name.text = articleData.author.ifEmpty {
                articleData.shareUser
            }
            // FIXME: 填充数据
            setOnClickListener {
                onItemClickListener?.let {
                    it(articleData)
                }
            }
        }
    }

    private var onItemClickListener: ((ArticleData) -> Unit)? = null

    fun setOnItemClickListener(listener: (ArticleData) -> Unit) {
        onItemClickListener = listener
    }
}
