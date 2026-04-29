package com.app.mshekari.ui.screens.order

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.app.mshekari.data.local.dao.CartDao
import com.app.mshekari.data.local.entity.TRVTCartItemEntity
import com.app.mshekari.data.repository.TRVTProductRepository
import com.app.mshekari.navigation.OrderForm
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TRVTOrderFormViewModel(
    savedStateHandle: SavedStateHandle,
    private val productRepository: TRVTProductRepository,
    private val cartDao: CartDao
) : ViewModel() {

    private val productId: Int = savedStateHandle.toRoute<OrderForm>().productId

    private val _customerName = MutableStateFlow("")
    val customerName: StateFlow<String> = _customerName.asStateFlow()

    private val _customerPhone = MutableStateFlow("")
    val customerPhone: StateFlow<String> = _customerPhone.asStateFlow()

    fun updateName(name: String) {
        _customerName.value = name
    }

    fun updatePhone(phone: String) {
        _customerPhone.value = phone
    }

    fun submitOrderToCart(onSuccess: () -> Unit) {
        val product = productRepository.getProductById(productId) ?: return

        viewModelScope.launch {
            val cartItem =
                TRVTCartItemEntity(
                    productId = product.id,
                    name = product.name,
                    description = product.description,
                    price = product.price,
                    imageUrl = product.imageUrl,
                    quantity = 1
                )
            cartDao.insertItem(cartItem)

            onSuccess()
        }
    }
}
