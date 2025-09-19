package com.demo.jetpackcompose_2025.tweetsapp.repositry

import android.util.Log
import com.demo.jetpackcompose_2025.tweetsapp.models.TweetListItem
import com.demo.jetpackcompose_2025.tweetsapp.models.TweetsResponse
import com.demo.jetpackcompose_2025.tweetsapp.retrofit.ApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import retrofit2.Response
import javax.inject.Inject

class TweetRepository @Inject constructor(private val apiService: ApiService) {

    private val _category = MutableStateFlow<List<String>>(emptyList())
    val category: StateFlow<List<String>> get() = _category

    private val _tweets = MutableStateFlow<List<TweetListItem>>(emptyList())
    val tweets: StateFlow<List<TweetListItem>> get() = _tweets

    suspend fun getCategories() {
        val response: Response<List<String>> = apiService.getCategories()
        Log.d("CategoryScreen", "isSuccess: ${response.isSuccessful}")
        Log.d("CategoryScreen", "body: ${response.body()}")
        Log.d("CategoryScreen", "response: ${response}")

        if (response.isSuccessful && response.body() != null) {
            _category.emit(response.body()!!)
        }
    }

    suspend fun getTweet(category: String) {
        val response: Response<List<TweetListItem>> = apiService.getTweetList("tweets[?(@.category==\"$category\")]")
        if (response.isSuccessful && response.body() != null) {
            _tweets.emit(response.body().orEmpty())
        }
    }
}