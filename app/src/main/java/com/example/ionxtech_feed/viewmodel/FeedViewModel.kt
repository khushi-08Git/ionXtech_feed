package com.example.ionxtech_feed.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ionxtech_feed.data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel managing the DailyFeed state and handling API interactions.
 */
class FeedViewModel(
    private val repository: PostRepository = PostRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<FeedUiState>(FeedUiState.Loading)
    val uiState: StateFlow<FeedUiState> = _uiState.asStateFlow()

    init {
        fetchPosts()
    }

    fun fetchPosts() {
        _uiState.value = FeedUiState.Loading
        viewModelScope.launch {
            repository.getPosts()
                .onSuccess { posts ->
                    _uiState.value = FeedUiState.Success(posts)
                }
                .onFailure { error ->
                    val errorMessage = when (error) {
                        is java.net.UnknownHostException -> "Unable to connect. Please check your internet connection and try again."
                        is java.net.SocketTimeoutException -> "Request timed out. Please try again."
                        else -> error.localizedMessage ?: "An error occurred while loading posts."
                    }
                    _uiState.value = FeedUiState.Error(errorMessage)
                }
        }
    }
}
