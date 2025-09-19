package com.demo.jetpackcompose_2025.quotesapp.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.demo.jetpackcompose_2025.quotesapp.datamanager.QuoteModelItem

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun QuoteList(data: ArrayList<QuoteModelItem> = arrayListOf(),onClick:(quoteModelItem:QuoteModelItem)-> Unit) {
    LazyColumn(content = {
        items(data){
            QuoteListItem(it,onClick)
        }
    })
}