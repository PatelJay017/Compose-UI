package com.demo.jetpackcompose_2025.quotesapp.datamanager

import androidx.compose.runtime.mutableStateOf
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object DataManager {

    var currentPage = mutableStateOf(Pages.LISTING)
    var currentQuote : QuoteModelItem? = null

    val objData = "[\n" +
            "  {\n" +
            "    \"text\": \"Genius is one percent inspiration and ninety-nine percent perspiration.\",\n" +
            "    \"author\": \"Thomas Edison\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"You can observe a lot just by watching.\",\n" +
            "    \"author\": \"Yogi Berra\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"A house divided against itself cannot stand.\",\n" +
            "    \"author\": \"Abraham Lincoln\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"Difficulties increase the nearer we get to the goal.\",\n" +
            "    \"author\": \"Johann Wolfgang von Goethe\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"Fate is in your hands and no one else's.\",\n" +
            "    \"author\": \"Byron Pulsifer\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"Life is 10% what happens to us and 90% how we react to it.\",\n" +
            "    \"author\": \"Charles R. Swindoll\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"The best way to predict your future is to create it.\",\n" +
            "    \"author\": \"Peter Drucker\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"Success usually comes to those who are too busy to be looking for it.\",\n" +
            "    \"author\": \"Henry David Thoreau\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"Don't watch the clock; do what it does. Keep going.\",\n" +
            "    \"author\": \"Sam Levenson\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"Believe you can and you're halfway there.\",\n" +
            "    \"author\": \"Theodore Roosevelt\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"I have not failed. I've just found 10,000 ways that won't work.\",\n" +
            "    \"author\": \"Thomas Edison\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"Whether you think you can or you think you can't, you're right.\",\n" +
            "    \"author\": \"Henry Ford\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"If you're going through hell, keep going.\",\n" +
            "    \"author\": \"Winston Churchill\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"You miss 100% of the shots you don’t take.\",\n" +
            "    \"author\": \"Wayne Gretzky\"\n" +
            "  },\n" +
            "  {\n" +
            "    \"text\": \"Hardships often prepare ordinary people for an extraordinary destiny.\",\n" +
            "    \"author\": \"C.S. Lewis\"\n" +
            "  }\n" +
            "]"


    fun getQuoteDataList(): ArrayList<QuoteModelItem> {
        val listType = object : TypeToken<List<QuoteModelItem>>() {}.type
        return Gson().fromJson(objData, listType)
    }

    fun switchPages(quoteModelItem:QuoteModelItem?){
        if (currentPage.value == Pages.LISTING){
            currentQuote = quoteModelItem
            currentPage.value = Pages.DETAIL
        }
        else {
            currentPage.value = Pages.LISTING
        }
    }

    enum class Pages{
        LISTING,
        DETAIL
    }
}