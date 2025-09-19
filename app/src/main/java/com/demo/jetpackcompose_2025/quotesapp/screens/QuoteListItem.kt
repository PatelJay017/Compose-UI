package com.demo.jetpackcompose_2025.quotesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demo.jetpackcompose_2025.R
import com.demo.jetpackcompose_2025.quotesapp.datamanager.QuoteModelItem

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun QuoteListItem(quoteModelItem:QuoteModelItem,onClick:(quoteModelItem:QuoteModelItem)-> Unit) {
    Card(
        shape = RectangleShape,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier
            .padding(top = 15.dp, start = 15.dp, end = 15.dp)
            .fillMaxWidth()
            .clickable {
                onClick.invoke(quoteModelItem)
            },
    ) {
        Row(
            modifier = Modifier.padding(12.dp)
        ) {
            Image(
                imageVector = Icons.Filled.FormatQuote,
                contentDescription = "",
                modifier = Modifier
                    .size(50.dp)
                    .rotate(180F)
                .background(Color.Black),
                colorFilter = ColorFilter.tint(Color.White)
            )

            Spacer(modifier = Modifier.padding(6.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = quoteModelItem.text,
                    fontSize = 15.sp,
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 8.dp, end = 3.dp),
                    fontFamily = FontFamily(
                        Font(R.font.winky_rough_variablefont_wght)
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.ExtraBold
                )
                Box(
                    modifier = Modifier
                        .height(1.dp)
                        .alpha(0.5f)
                        .fillMaxWidth(.4f)
                        .background(Color.Gray)
                )
                Text(
                    text = quoteModelItem.author,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 7.dp),
                    fontFamily = FontFamily(
                        Font(R.font.winky_rough_variablefont_wght)
                    ),
                    fontWeight = FontWeight.Thin
                )
            }
        }
    }
}