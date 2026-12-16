package com.example.ionxtech_feed.viewmodel

import com.example.ionxtech_feed.data.model.Post

/**
 * Sealed interface representing UI states of the feed screen.
 */
sealed interface FeedUiState {
    data object Loading : FeedUiState
    data class Success(val posts: List<Post>) : FeedUiState
    data class Error(val message: String) : FeedUiState
}
