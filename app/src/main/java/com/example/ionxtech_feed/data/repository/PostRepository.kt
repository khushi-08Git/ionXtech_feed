package com.example.ionxtech_feed.data.repository

import com.example.ionxtech_feed.data.model.Post
import com.example.ionxtech_feed.data.remote.ApiService
import com.example.ionxtech_feed.data.remote.RetrofitClient
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repository responsible for fetching post data from the remote API using Coroutines.
 */
class PostRepository(
    private val apiService: ApiService = RetrofitClient.apiService,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
) {
    suspend fun getPosts(): Result<List<Post>> = withContext(ioDispatcher) {
        try {
            val response = apiService.getPosts()
            Result.success(response.posts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
