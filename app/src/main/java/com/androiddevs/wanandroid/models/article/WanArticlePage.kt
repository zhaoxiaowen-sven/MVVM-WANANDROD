package com.androiddevs.wanandroid.models.article

import com.google.gson.annotations.SerializedName

data class WanArticlePage(
    val curPage: Int,
    @SerializedName("datas", alternate = ["articles"])
    val articles: MutableList<Article>,
    val offset: Int,
    val over: Boolean,
    val pageCount: Int,
    val size: Int,
    val total: Int
)

