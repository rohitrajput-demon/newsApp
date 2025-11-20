package com.phoenix.tech.mydummyapplication.data.repository

import com.phoenix.tech.mydummyapplication.data.NewsApiService
import com.phoenix.tech.mydummyapplication.data.models.Article
import com.phoenix.tech.mydummyapplication.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class NewsRepository @Inject constructor(private val api: NewsApiService) {


    fun getTopHeadlines(): Flow<Resource<List<Article>>> = flow {
        emit(Resource.Loading)
        try {
            val resp = api.topHeadlines()
            if (resp.status == "ok") {
                emit(Resource.Success(resp.articles))
            } else {
                emit(Resource.Error("API status: ${resp.status ?: "unknown"}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Unknown error"))
        }
    }
}