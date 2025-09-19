package com.demo.jetpackcompose_2025.quotesapp.datamanager

class QuoteModel : ArrayList<QuoteModelItem>()

data class QuoteModelItem(
    val author: String,
    val text: String
)