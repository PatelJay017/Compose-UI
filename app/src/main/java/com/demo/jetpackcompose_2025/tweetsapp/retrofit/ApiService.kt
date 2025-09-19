package com.demo.jetpackcompose_2025.tweetsapp.retrofit

import com.demo.jetpackcompose_2025.tweetsapp.models.TweetListItem
import com.demo.jetpackcompose_2025.tweetsapp.models.TweetsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers

interface ApiService {

    @GET("v3/b/680463d18561e97a50036364?meta=false")
    suspend fun getTweetList(
        @Header("X-JSON-Path") category: String
    ): Response<List<TweetListItem>>

    @GET("v3/b/680463d18561e97a50036364?meta=false")
    @Headers("X-JSON-Path:tweets..category")
    suspend fun getCategories(): Response<List<String>>

}