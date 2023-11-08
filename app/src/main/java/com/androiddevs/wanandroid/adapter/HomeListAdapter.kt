package com.androiddevs.wanandroid.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.wanandroid.models.article.Article
import kotlinx.android.synthetic.main.item_home_article_preview.view.name
import kotlinx.android.synthetic.main.item_home_article_preview.view.time
import kotlinx.android.synthetic.main.item_home_article_preview.view.title
import kotlinx.android.synthetic.main.item_home_article_preview.view.type
import kotlinx.android.synthetic.main.item_home_article_preview.view.img_collect

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/27
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class HomeListAdapter : ListAdapter<Article, HomeListAdapter.ViewHolder>(DifferCallBack()) {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

    class DifferCallBack : DiffUtil.ItemCallback<Article>() {
        override fun areItemsTheSame(oldItem: Article, newItem: Article): Boolean {
            return oldItem.link == newItem.link
        }

        override fun areContentsTheSame(oldItem: Article, newItem: Article): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_home_article_preview, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val articleData = getItem(position)
        holder.itemView.apply {
            title.text = articleData.title
            time.text = articleData.niceDate
            type.text = articleData.superChapterName
            name.text = articleData.author.ifEmpty {
                articleData.shareUser
            }
            if (articleData.collect) {
                img_collect.setImageResource(R.drawable.icon_collect_2)
            } else {
                img_collect.setImageResource(R.drawable.icon_collect_1)
            }


//            img_collect =
            // FIXME: 填充数据
            setOnClickListener { view->
                Log.i("zxw", "item clicked")
                onItemClickListener?.let {
                    when(view.id) {
                        img_collect.id ->{
                            it(articleData, true, position)
                        }
                        else -> {
                            it(articleData, false, position)
                        }
                    }
                }
            }

            img_collect.setOnClickListener {
                Log.i("zxw", "img_collect clicked 11")
                onItemClickListener?.let {
                    Log.i("zxw", "img_collect clicked 222")
                    it(articleData, true, position)
                }
            }
        }
    }

    private var onItemClickListener: ((Article, Boolean, Int) -> Unit)? = null

    fun setOnItemClickListener(listener: (Article,Boolean, Int) -> Unit, ) {
        onItemClickListener = listener
    }
}