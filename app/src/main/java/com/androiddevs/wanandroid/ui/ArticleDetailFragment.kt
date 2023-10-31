package com.androiddevs.wanandroid.ui

import android.os.Bundle
import android.view.View
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.mvvmnewsapp.ui.NewsActivity
import com.androiddevs.mvvmnewsapp.ui.NewsViewModel
import com.androiddevs.mvvmnewsapp.ui.fragments.ArticleFragmentArgs
import com.google.android.material.snackbar.Snackbar
import kotlinx.android.synthetic.main.fragment_article.fab
import kotlinx.android.synthetic.main.fragment_article.webView

/**
 * @Author : zhaoxiaowen
 * @Date : 2023/10/25
 * @Email : zhaoxiaowen@vivo.com
 * @Company : www.vivo.com
 * @Description :
 */
class ArticleDetailFragment : Fragment(R.layout.fragment_home_article) {
    lateinit var viewModel: HomeViewModel

    val args: ArticleDetailFragmentArgs by navArgs()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = (activity as HomeActivity).viewModel

        val article = args.homeArticle

        webView.apply {
            webViewClient = WebViewClient()
            loadUrl(article.link)
        }

        fab.setOnClickListener {
//            viewModel.saveArticle(article)
//            Snackbar.make(view, "article saved successfully", Snackbar.LENGTH_SHORT).show()
        }
    }


}