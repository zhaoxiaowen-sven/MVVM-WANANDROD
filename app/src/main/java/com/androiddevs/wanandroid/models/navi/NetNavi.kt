package com.androiddevs.wanandroid.models.navi

import com.androiddevs.wanandroid.models.article.Article

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/11/2
 * @Email : 
 * @Company : 
 * @Description :
 */
data class NetNavi(
    val cid: Int,
    val name: String,
    val articles: List<Article>
) {
    var chosenState: Boolean = false
}