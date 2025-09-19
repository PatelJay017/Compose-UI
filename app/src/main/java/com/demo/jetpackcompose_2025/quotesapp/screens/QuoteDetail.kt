package com.demo.jetpackcompose_2025.quotesapp.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demo.jetpackcompose_2025.R
import com.demo.jetpackcompose_2025.quotesapp.datamanager.DataManager
import com.demo.jetpackcompose_2025.quotesapp.datamanager.QuoteModelItem

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun QuoteDetail(quoteModelItem: QuoteModelItem) {

    BackHandler {
        DataManager.switchPages(null)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.sweepGradient(
                    colors = listOf(
                        Color(0xFFffffff),
                        Color(0xFFE3E3E3),
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RectangleShape,
            elevation = CardDefaults.cardElevation(8.dp),
            modifier = Modifier
                .padding(32.dp)
                .background(Color.White)
        ) {
            Column(
                modifier = Modifier.padding(16.dp, 24.dp)
            ) {
                Image(
                    imageVector = Icons.Filled.FormatQuote,
                    modifier = Modifier
                        .padding(8.dp)
                        .size(50.dp)
                        .rotate(180F)
                        .background(Color.Black),
                    contentDescription = "",
                    colorFilter = ColorFilter.tint(Color.White)
                )
                Text(
                    text = quoteModelItem.text,
                    modifier = Modifier.padding(8.dp),
                    fontFamily = FontFamily(Font(R.font.winky_rough_variablefont_wght)),
                    fontSize = 18.sp,
                    color = Color.Black
                )
                Text(
                    text = quoteModelItem.author,
                    modifier = Modifier.padding(horizontal = 8.dp),
                    color = Color.Gray
                )
            }

        }
    }
}