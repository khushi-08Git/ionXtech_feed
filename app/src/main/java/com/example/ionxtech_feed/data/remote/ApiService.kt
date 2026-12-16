package com.example.ionxtech_feed.data.remote

import com.example.ionxtech_feed.data.model.PostResponse
import retrofit2.http.GET

/**
 * Retrofit service interface defining API endpoints for DailyFeed.
 * Fetches real English posts from DummyJSON API.
 */
interface ApiService {
    @GET("posts")
    suspend fun getPosts(): PostResponse
}
