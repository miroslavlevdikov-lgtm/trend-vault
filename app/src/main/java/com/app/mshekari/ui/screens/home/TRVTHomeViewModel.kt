package com.app.mshekari.ui.screens.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ArticleCard(
    val id: Int,
    val title: String,
    val description: String,
    val imageUrl: String
)

class TRVTHomeViewModel : ViewModel() {

    private val _articles = MutableStateFlow<List<ArticleCard>>(emptyList())
    val articles: StateFlow<List<ArticleCard>> = _articles.asStateFlow()

    init {
        loadArticles()
    }

    private fun loadArticles() {
        val dummyData =
            listOf(
                ArticleCard(
                    1,
                    "Top 10 Energy Efficient Appliances",
                    "Learn how to lower your electricity bill with modern tech.",
                    "https://www.stelrad.com/wp-content/uploads/2024/08/shutterstock_2473408983-2.jpg"
                ),
                ArticleCard(
                    2,
                    "Creating a Smart Kitchen",
                    "Integrate IoT devices for a seamless cooking experience.",
                    "https://images.unsplash.com/photo-1556911220-e15b29be8c8f?auto=format&fit=crop&q=80&w=800"
                ),
                ArticleCard(
                    3,
                    "Appliance Maintenance 101",
                    "Extend the life of your household items with these tips.",
                    "https://images.unsplash.com/photo-1581092160562-40aa08e78837?auto=format&fit=crop&q=80&w=800"
                )
            )
        _articles.value = dummyData
    }

    fun getArticle(id: Int): ArticleCard? {
        return articles.value.find { it.id == id }
    }
}
