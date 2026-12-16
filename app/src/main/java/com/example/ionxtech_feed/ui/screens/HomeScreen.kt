package com.example.ionxtech_feed.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ionxtech_feed.ui.components.ErrorView
import com.example.ionxtech_feed.ui.components.FeedHeader
import com.example.ionxtech_feed.ui.components.LoadingView
import com.example.ionxtech_feed.ui.components.PostCard
import com.example.ionxtech_feed.viewmodel.FeedUiState
import com.example.ionxtech_feed.viewmodel.FeedViewModel

/**
 * Main Home Screen displaying DailyFeed content.
 * Observes UI state using collectAsStateWithLifecycle.
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: FeedViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (val state = uiState) {
                is FeedUiState.Loading -> {
                    FeedHeader()
                    LoadingView()
                }

                is FeedUiState.Error -> {
                    FeedHeader()
                    ErrorView(
                        message = state.message,
                        onRetry = { viewModel.fetchPosts() }
                    )
                }

                is FeedUiState.Success -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            FeedHeader(postCount = state.posts.size)
                        }

                        items(
                            items = state.posts,
                            key = { post -> post.id }
                        ) { post ->
                            PostCard(
                                post = post,
                                modifier = Modifier.padding(horizontal = 20.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
