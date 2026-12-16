package com.example.ionxtech_feed.data.model

import com.google.gson.annotations.SerializedName

/**
 * Reactions count for a post.
 */
data class Reactions(
    @SerializedName("likes") val likes: Int = 0,
    @SerializedName("dislikes") val dislikes: Int = 0,
)

/**
 * Data model representing an article/post retrieved from the DummyJSON English API.
 */
data class Post(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("body") val body: String,
    @SerializedName("userId") val userId: Int = 0,
    @SerializedName("tags") val tags: List<String> = emptyList(),
    @SerializedName("reactions") val reactions: Reactions = Reactions(),
    @SerializedName("views") val views: Int = 0,
)

/**
 * API Response wrapper for the DummyJSON posts endpoint.
 */
data class PostResponse(
    @SerializedName("posts") val posts: List<Post>,
    @SerializedName("total") val total: Int = 0,
    @SerializedName("skip") val skip: Int = 0,
    @SerializedName("limit") val limit: Int = 0,
)
