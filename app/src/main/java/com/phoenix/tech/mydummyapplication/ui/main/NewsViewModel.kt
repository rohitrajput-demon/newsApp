package com.phoenix.tech.mydummyapplication.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.phoenix.tech.mydummyapplication.data.models.Article
import com.phoenix.tech.mydummyapplication.data.repository.NewsRepository
import com.phoenix.tech.mydummyapplication.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NewsUiState(
    val isLoading: Boolean = false,
    val articles: List<Article> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class NewsViewModel @Inject constructor(
    private val repo: NewsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState: StateFlow<NewsUiState> get() = _uiState

    init {
        fetchArticles()
    }

    fun fetchArticles() {
        viewModelScope.launch {
            repo.getTopHeadlines().collectLatest { resource ->
                when (resource) {

                    is Resource.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                            error = null
                        )
                    }

                    is Resource.Success -> {
                        _uiState.value = NewsUiState(
                            isLoading = false,
                            articles = resource.data
                        )
                    }

                    is Resource.Error -> {
                        _uiState.value = NewsUiState(
                            isLoading = false,
                            articles = emptyList(),
                            error = resource.message
                        )
                    }
                }
            }
        }
    }
}
