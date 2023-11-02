package com.androiddevs.wanandroid.ui.fragment.navi

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.androiddevs.mvvmnewsapp.R
import kotlinx.android.synthetic.main.fragment_article.fab

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/25
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class KnowledgeSiteFragment : Fragment(R.layout.fragment_home_article) {

//    val args: ArticleDetailFragmentArgs by navArgs()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//        val article = args.wanArticle

//        webView.apply {
//            webViewClient = WebViewClient()
//            loadUrl(article.link)
//        }

        fab.setOnClickListener {
//            viewModel.saveArticle(article)
//            Snackbar.make(view, "article saved successfully", Snackbar.LENGTH_SHORT).show()
        }
    }


}