package com.demo.jetpackcompose_2025.ui.practice

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.demo.jetpackcompose_2025.R


@Preview(showSystemUi = true, showBackground = true)
@Composable
fun DisplayItemList() {
    val items = remember { getItemList() }

    LazyColumn(content = {
        items(items, key = { it.title }) {
            ItemsView(it.imageId, it.title, it.role)
        }
    })
}

@Composable
fun ItemsView(imageId: Int, title: String, role: String) {

    Card(
        modifier = Modifier.padding(10.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Yellow)
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val painter = rememberAsyncImagePainter(model = imageId)

            Image(
                modifier = Modifier
                    .size(60.dp)
                    .padding(5.dp),
                painter = painter, contentDescription = ""
            )
            Column {
                Text(
                    modifier = Modifier.padding(start = 10.dp),
                    text = title,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    modifier = Modifier.padding(start = 10.dp),
                    text = role,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Thin,
                    color = Color.Black
                )
            }
        }
    }


}

data class ItemList(val imageId: Int, val title: String, val role: String)

fun getItemList(): MutableList<ItemList> {
    return mutableListOf(
        ItemList(R.drawable.bb, "Amit Sharma", "Sr Android Developer"),
        ItemList(R.drawable.dd, "Neha Verma", "UI/UX Designer"),
        ItemList(R.drawable.ff, "Raj Mehta", "Project Manager"),
        ItemList(R.drawable.ee, "Kavita Joshi", "QA Engineer"),
        ItemList(R.drawable.cc, "Ankit Patel", "Flutter Developer"),
        ItemList(R.drawable.aa, "Deepika Rao", "DevOps Engineer"),
        ItemList(R.drawable.bb, "Rahul Singh", "Kotlin Developer"),
        ItemList(R.drawable.dd, "Isha Reddy", "Tech Lead"),
        ItemList(R.drawable.ee, "Karan Thakur", "Product Owner"),
        ItemList(R.drawable.ff, "Tanya Nair", "Backend Developer"),
        ItemList(R.drawable.aa, "Vikas Soni", "Android Intern"),
        ItemList(R.drawable.cc, "Sneha Kulkarni", "Mobile Architect"),
        ItemList(R.drawable.bb, "Manish Yadav", "Software Engineer"),
        ItemList(R.drawable.ff, "Ritu Kapoor", "Agile Coach"),
        ItemList(R.drawable.dd, "Arjun Bansal", "Sr Kotlin Developer"),
        ItemList(R.drawable.ee, "Priya Das", "UI Developer"),
        ItemList(R.drawable.aa, "Sahil Khan", "QA Tester"),
        ItemList(R.drawable.cc, "Simran Kaur", "Scrum Master"),
        ItemList(R.drawable.bb, "Rohan Jain", "React Native Developer"),
        ItemList(R.drawable.ff, "Divya Pillai", "Sr Mobile Developer"),
        ItemList(R.drawable.ee, "Harshita Gupta", "Technical Analyst"),
        ItemList(R.drawable.dd, "Nikhil Dube", "Jr Android Developer"),
        ItemList(R.drawable.cc, "Megha Bhat", "Team Lead"),
        ItemList(R.drawable.aa, "Aditya Roy", "UI/UX Lead"),
        ItemList(R.drawable.bb, "Komal Shah", "Sr Flutter Developer"),
        ItemList(R.drawable.ff, "Yash Tyagi", "Software Consultant"),
        ItemList(R.drawable.ee, "Anjali Menon", "Release Manager"),
        ItemList(R.drawable.cc, "Siddharth Chauhan", "Frontend Engineer"),
        ItemList(R.drawable.dd, "Mitali Vyas", "Android Tech Lead"),
        ItemList(R.drawable.bb, "Pooja Desai", "Mobile QA Lead")
    )
}
