package com.demo.jetpackcompose_2025.tweetsapp.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.jetpackcompose_2025.tweetsapp.repositry.TweetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val repository: TweetRepository
) : ViewModel() {

    val categories: StateFlow<List<String>> get() = repository.category

    init {
        viewModelScope.launch {
            Log.d("CategoryScreen", "viewmodel init called")
            repository.getCategories()
        }
    }
}