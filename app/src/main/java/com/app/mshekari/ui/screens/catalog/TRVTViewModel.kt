package com.app.mshekari.ui.screens.catalog

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.app.mshekari.data.repository.Product
import com.app.mshekari.data.repository.TRVTProductRepository
import com.app.mshekari.navigation.TRVT
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TRVTViewModel(
        savedStateHandle: SavedStateHandle,
        private val productRepository: TRVTProductRepository
) : ViewModel() {

    private val productId: Int = savedStateHandle.toRoute<TRVT>().productId

    private val _product = MutableStateFlow<Product?>(null)
    val product: StateFlow<Product?> = _product.asStateFlow()

    init {
        loadProduct()
    }

    private fun loadProduct() {
        _product.value = productRepository.getProductById(productId)
    }
}
