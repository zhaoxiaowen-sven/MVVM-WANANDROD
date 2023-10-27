package com.androiddevs.mvvmnewsapp.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.androiddevs.mvvmnewsapp.NewsApplication
import com.androiddevs.mvvmnewsapp.R
import com.androiddevs.mvvmnewsapp.adapter.NewsAdapter
import com.androiddevs.mvvmnewsapp.db.ArticleDataBase
import kotlinx.android.synthetic.main.activity_news.bottomNavigationView
import kotlinx.android.synthetic.main.activity_news.newsNavHostFragment
import kotlinx.android.synthetic.main.fragment_breaking_news.rvBreakingNews

class NewsActivity : AppCompatActivity() {

    val viewModel : NewsViewModel  by viewModels {
        NewsViewModel.NewViewModelFactory(app = application, newsRepository = (application as NewsApplication).repository)
    }
//    lateinit var viewModel : NewsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        val newsRepository = NewsRepository(ArticleDataBase(this))
//        viewModel = ViewModelProvider(this, NewsViewModel.NewViewModelFactory(newsRepository)).get(NewsViewModel::class.java)
        setContentView(R.layout.activity_news)
        bottomNavigationView.setupWithNavController(newsNavHostFragment.findNavController())

    }
}
