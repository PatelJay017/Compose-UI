package com.demo.jetpackcompose_2025.tweetsapp.presentation.screens

import android.util.Log
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.demo.jetpackcompose_2025.R
import com.demo.jetpackcompose_2025.tweetsapp.viewmodel.CategoryViewModel

@Composable
fun CategoryScreen(onItemClick: (String)-> Unit) {
    val categoryViewModel : CategoryViewModel = hiltViewModel()
    val categories by categoryViewModel.categories.collectAsState()

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(4.dp)
    ) {
        items(categories.distinct()){
            CategoryItem(item = it,onItemClick)
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CategoryItem(item: String,onItemClick: (String)-> Unit) {
    Log.d("CategoryScreen", "item: $item")

    Box(
        modifier = Modifier
            .padding(4.dp)
            .size(180.dp)
            .clip(RoundedCornerShape(10.dp))
            .paint(painterResource(id = R.drawable.background), contentScale = ContentScale.Crop)
            .border(1.dp, Color(0xFFEEEEEE))
            .clickable { onItemClick.invoke(item) },
        contentAlignment = Alignment.BottomCenter
    ) {
        Text(
            text = item,
            modifier = Modifier
                .padding(0.dp, 20.dp)
            ,
            color = Color.White,
            fontSize = 18.sp,
            fontFamily = FontFamily(Font(R.font.winky_rough_variablefont_wght)),
            fontWeight = FontWeight.Bold
        )

    }

}