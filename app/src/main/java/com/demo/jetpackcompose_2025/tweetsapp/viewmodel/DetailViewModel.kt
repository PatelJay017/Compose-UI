package com.demo.jetpackcompose_2025.tweetsapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.jetpackcompose_2025.tweetsapp.models.TweetListItem
import com.demo.jetpackcompose_2025.tweetsapp.repositry.TweetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: TweetRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val tweets: StateFlow<List<TweetListItem>> get() = repository.tweets

    init {
        val category = savedStateHandle.get<String>("itemId") ?: "Motivation"
        viewModelScope.launch {
            repository.getTweet(category)
        }
    }
}