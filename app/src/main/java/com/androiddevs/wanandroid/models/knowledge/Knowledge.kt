package com.androiddevs.wanandroid.models.knowledge

import com.androiddevs.wanandroid.models.article.Article

data class Knowledge(
    val articleList: List<Article>,
    val author: String,
    val children: List<Any>,
    val courseId: Int,
    val cover: String,
    val desc: String,
    val id: Int,
    val lisense: String,
    val lisenseLink: String,
    val name: String,
    val order: Int,
    val parentChapterId: Int,
    val type: Int,
    val userControlSetTop: Boolean,
    val visible: Int
)