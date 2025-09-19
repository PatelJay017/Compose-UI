package com.demo.jetpackcompose_2025.tweetsapp.presentation.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.demo.jetpackcompose_2025.R
import com.demo.jetpackcompose_2025.tweetsapp.models.TweetListItem
import com.demo.jetpackcompose_2025.tweetsapp.viewmodel.DetailViewModel

@Composable
fun DetailScreen() {
    val detailViewModel: DetailViewModel = hiltViewModel()
    val tweets = detailViewModel.tweets.collectAsState()

    if (tweets.value.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "Loading...", color = Color.Black)
        }
    } else {
        LazyColumn(
            content = {
                items(tweets.value) {
                    DetailItem(it)
                }
            }
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun DetailItem(tweetListItem: TweetListItem) {
    Text(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 15.dp, bottom = 0.dp, start = 10.dp, end = 10.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(5.dp))
            .padding(15.dp),
        text = tweetListItem.tweet,
        fontSize = 12.sp,
        fontFamily = FontFamily(Font(R.font.winky_rough_variablefont_wght)),
        textAlign = TextAlign.Justify
    )
}