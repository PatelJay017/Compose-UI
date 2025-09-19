package com.demo.jetpackcompose_2025.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


@Preview(showSystemUi = true, showBackground = true)
@Composable
fun NotificationScreen() {

    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        NotificationCounter()
    }
}


@Composable
fun NotificationCounter() {
    Column(verticalArrangement = Arrangement.Center) {

        Text(text = "You have sent 0 notification")
        Button(onClick = {}) {
            Text(text = "Send Notification")
        }
    }
}