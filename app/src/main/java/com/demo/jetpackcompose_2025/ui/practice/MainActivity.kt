package com.demo.jetpackcompose_2025.ui.practice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.demo.jetpackcompose_2025.R
import com.demo.jetpackcompose_2025.quotesapp.datamanager.DataManager
import com.demo.jetpackcompose_2025.quotesapp.datamanager.QuoteModelItem
import com.demo.jetpackcompose_2025.quotesapp.screens.QuoteDetail
import com.demo.jetpackcompose_2025.quotesapp.screens.QuoteListItem
import com.demo.jetpackcompose_2025.quotesapp.screens.QuoteScreen
import com.demo.jetpackcompose_2025.ui.theme.JetpackCompose2025Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val quoteList = DataManager.getQuoteDataList()

            if (DataManager.currentPage.value == DataManager.Pages.LISTING){
                QuoteScreen(quoteList) {
                    DataManager.switchPages(it)
                }
            } else {
                DataManager.currentQuote?.let { QuoteDetail(quoteModelItem = it) }
            }
        }
    }
}

@Composable
private fun Circularshape() {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.square_image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(200.dp)
                .border(5.dp, Color.Black, CircleShape)
                .clip(CircleShape)
        )
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier,
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Green
    )
}

@Composable
fun StaticListView() {

    Column(modifier = Modifier.padding(10.dp)) {
        StaticItem(R.drawable.aa, "Jay Prajapati", "PHP Developer")
        StaticItem(R.drawable.bb, "Meet Shah", "iOS Developer")
        StaticItem(R.drawable.cc, "Dipak Mistry", "Web Developer")
        StaticItem(R.drawable.dd, "Vijay Panchal", "Kotlin Developer")
        StaticItem(R.drawable.ff, "Divya Mer", "Android Developer")
    }
}

@Composable
fun StaticItem(imageId: Int, name: String, role: String) {
    Spacer(modifier = Modifier.padding(top = 5.dp))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.Gray)
            .padding(5.dp)
    ) {
        Image(
            modifier = Modifier
                .size(100.dp)
                .padding(10.dp),
            painter = painterResource(imageId), contentDescription = ""
        )
        Column(
            modifier = Modifier.padding(top = 15.dp),
        ) {
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                color = Color.Black
            )
            Text(
                text = role,
                fontWeight = FontWeight.Thin,
                fontSize = 20.sp,
                color = Color.Black
            )
        }
    }
}

@Composable
fun RowExample() {

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Green),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("SK", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Text("JP", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Text("DK", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Text("RV", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Color.Black)

    }

}

@Composable
fun ColumnExample() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Blue)
            .padding(10.dp),
        verticalArrangement = Arrangement.SpaceAround,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hello Suresh!",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Green
        )
        Text(
            text = "Hello Himani!",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Green
        )
        Text(
            text = "Hello Heli!",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Green
        )
        Text(
            text = "Hello Meet!",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Green
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    JetpackCompose2025Theme {
        //Greeting("Android")
        // ColumnExample()
        //RowExample()
        //StaticListView()
        //Circularshape()
    }
}