package com.androiddevs.wanandroid.ui.fragment.article

import android.os.Bundle
import android.view.View
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.mvvmnewsapp.ui.fragments.ArticleFragmentArgs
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

//    private val args: ArticleDetailFragmentArgs by navArgs()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var link = arguments?.getString("link")?:""
        if (link.isEmpty()) {
            val args : ArticleDetailFragmentArgs by navArgs()
            link = args.wanArticle.link ?:""

        }
        webView.apply {
            if (link.isNotEmpty()) {
                webViewClient = WebViewClient()
                loadUrl(link)
            }
        }

        fab.setOnClickListener {
//            viewModel.saveArticle(article)
//            Snackbar.make(view, "article saved successfully", Snackbar.LENGTH_SHORT).show()
        }
    }


}