package com.demo.jetpackcompose_2025.basicUI

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun TextSelection() {
    Text(
        modifier = Modifier.fillMaxSize(),
        text = LONG_TEXT
    )
}





const val LONG_TEXT = "The term universal refers to something that is applicable, relevant, or true in all cases or for all people. It often signifies ideas, values, or concepts that transcend boundaries, such as universal human rights, which apply to all individuals regardless of nationality or culture. In science, universal laws like gravity or motion describe consistent patterns observed across the universe. Universal symbols, such as a heart representing love, are understood across cultures. In technology, universal standards help different systems work together seamlessly. The idea of being universal promotes inclusivity and global unity. It emphasizes commonality over differences, making it a powerful concept in philosophy, ethics, and communication."