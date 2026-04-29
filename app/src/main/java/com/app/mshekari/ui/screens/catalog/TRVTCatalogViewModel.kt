package com.app.mshekari.ui.screens.catalog

import androidx.lifecycle.ViewModel
import com.app.mshekari.data.repository.Product
import com.app.mshekari.data.repository.TRVTProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TRVTCatalogViewModel(private val productRepository: TRVTProductRepository) : ViewModel() {

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        val cats = mutableListOf("All")
        cats.addAll(productRepository.getCategories())
        _categories.value = cats

        _products.value = productRepository.getProducts()
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
        _products.value = productRepository.getProductsByCategory(category)
    }
}
