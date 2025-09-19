package com.demo.jetpackcompose_2025.quotesapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demo.jetpackcompose_2025.R
import com.demo.jetpackcompose_2025.quotesapp.datamanager.QuoteModelItem

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun QuoteScreen(data: ArrayList<QuoteModelItem> = arrayListOf(),onClick:(quoteModelItem:QuoteModelItem)-> Unit) {
    Column {
        Text(
            text = "Quotes App",
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontFamily = FontFamily(Font(R.font.winky_rough_variablefont_wght)),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        QuoteList(data,onClick)

    }
}