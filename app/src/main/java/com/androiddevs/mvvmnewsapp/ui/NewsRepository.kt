package com.androiddevs.mvvmnewsapp.ui

import com.androiddevs.mvvmnewsapp.api.NewsAPI
import com.androiddevs.mvvmnewsapp.db.ArticleDao
import com.androiddevs.mvvmnewsapp.models.Article
import com.androiddevs.mvvmnewsapp.models.NewsResponse
import retrofit2.Response
import javax.inject.Inject

class NewsRepository @Inject constructor(
    private val articleDao: ArticleDao,
    private val api: NewsAPI
) {
    suspend fun getBreakingNews(countryCode: String, pageNumber: Int) =
        api.getBreakingNews(countryCode, pageNumber)

    suspend fun searchNews(query: String, searchNewsPage: Int): Response<NewsResponse> {
        return api.searchForNews(query, searchNewsPage)
    }

    suspend fun upsert(article: Article) {
        articleDao.upsert(article)
    }

    fun getSavedNews() = articleDao.getAllArticles()

    suspend fun delete(article: Article) = articleDao.delete(article)
}
