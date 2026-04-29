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
                    "5 Interior Trends Dominating 2026",
                    "From moody tones to organic shapes, these are the looks redefining modern homes.",
                    "https://images.unsplash.com/photo-1618221195710-dd6b41faaea6?auto=format&fit=crop&q=80&w=800"
                ),
                ArticleCard(
                    2,
                    "How Smart Appliances Cut Your Bills",
                    "Connected devices are slashing energy costs. Here is what is worth investing in.",
                    "https://images.unsplash.com/photo-1558002038-1055907df827?auto=format&fit=crop&q=80&w=800"
                ),
                ArticleCard(
                    3,
                    "The Minimalist Kitchen Playbook",
                    "Strip back the clutter and let every appliance earn its place on your counter.",
                    "https://images.unsplash.com/photo-1556909211-36987daf7b4d?auto=format&fit=crop&q=80&w=800"
                ),
                ArticleCard(
                    4,
                    "Outdoor Living Essentials",
                    "Extend your home's comfort beyond four walls with our handpicked seasonal picks.",
                    "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?auto=format&fit=crop&q=80&w=800"
                )
            )
        _articles.value = dummyData
    }

    fun getArticle(id: Int): ArticleCard? {
        return articles.value.find { it.id == id }
    }
}
