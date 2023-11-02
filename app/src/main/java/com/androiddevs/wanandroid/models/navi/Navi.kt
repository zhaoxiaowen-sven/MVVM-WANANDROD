package com.androiddevs.wanandroid.models.navi

import com.androiddevs.wanandroid.models.article.Article

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/2
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
data class Navi(
    val cid: Int,
    val name: String,
    val articles: List<Article>
) {
    var chosenState: Boolean = false
}

data class NaviContent(val chapterId: Int, val chapterName: String, val list: List<Article>)

data class NaviIndex(val articleData: Article, var chosenState: Boolean = false)