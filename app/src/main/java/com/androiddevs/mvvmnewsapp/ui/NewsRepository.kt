package com.androiddevs.mvvmnewsapp.ui

import com.androiddevs.mvvmnewsapp.api.RetrofitInstance
import com.androiddevs.mvvmnewsapp.models.Article
import com.androiddevs.mvvmnewsapp.models.NewsResponse
import com.androiddevs.mvvmnewsapp.db.ArticleDataBase
import retrofit2.Response

class NewsRepository(private val db : ArticleDataBase) {

    suspend fun getBreakingNews(countryCode : String, pageNumber: Int)=
         RetrofitInstance.api.getBreakingNews(countryCode, pageNumber)

    suspend fun searchNews(query: String, searchNewsPage: Int): Response<NewsResponse> {
        return RetrofitInstance.api.searchForNews(query, searchNewsPage)
    }

    suspend fun upsert(article : Article) {
        db.getArticleDao().upsert(article)
    }

    fun getSavedNews() = db.getArticleDao().getAllArticles()

    suspend fun delete(article: Article) = db.getArticleDao().delete(article)
}
