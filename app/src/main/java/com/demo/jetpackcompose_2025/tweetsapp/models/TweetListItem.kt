package com.demo.jetpackcompose_2025.tweetsapp.models

data class TweetListItem(
    val category: String,
    val tweet: String
)

data class TweetsResponse(
    val tweets: List<TweetListItem>
)