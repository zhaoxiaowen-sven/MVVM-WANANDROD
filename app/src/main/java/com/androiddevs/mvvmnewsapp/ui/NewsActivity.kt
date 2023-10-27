package com.androiddevs.mvvmnewsapp.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import com.androiddevs.mvvmnewsapp.NewsApplication
import com.androiddevs.mvvmnewsapp.R
import kotlinx.android.synthetic.main.activity_news.bottomNavigationView
import kotlinx.android.synthetic.main.activity_news.newsNavHostFragment

class NewsActivity : AppCompatActivity() {

    val viewModel: NewsViewModel by viewModels {
        NewsViewModel.NewViewModelFactory(
            app = application,
            newsRepository = (application as NewsApplication).repository
        )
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
