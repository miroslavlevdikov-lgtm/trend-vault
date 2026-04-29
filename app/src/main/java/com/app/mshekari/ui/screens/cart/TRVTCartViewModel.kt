package com.app.mshekari.ui.screens.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.mshekari.data.local.dao.CartDao
import com.app.mshekari.data.local.dao.OrderDao
import com.app.mshekari.data.local.entity.TRVTCartItemEntity
import com.app.mshekari.data.local.entity.TRVTOrderEntity
import java.util.UUID
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class TRVTCartViewModel(private val cartDao: CartDao, private val orderDao: OrderDao) : ViewModel() {

    private val _cartItems = MutableStateFlow<List<TRVTCartItemEntity>>(emptyList())
    val cartItems: StateFlow<List<TRVTCartItemEntity>> = _cartItems.asStateFlow()

    private val _totalAmount = MutableStateFlow(0.0)
    val totalAmount: StateFlow<Double> = _totalAmount.asStateFlow()

    init {
        cartDao.getAllCartItems()
                .onEach { items ->
                    _cartItems.value = items
                    _totalAmount.value = items.sumOf { it.price * it.quantity }
                }
                .launchIn(viewModelScope)
    }

    fun removeItem(item: TRVTCartItemEntity) {
        viewModelScope.launch { cartDao.deleteItem(item) }
    }

    fun confirmReservation(onConfirmed: (String) -> Unit) {
        viewModelScope.launch {
            val items = _cartItems.value
            if (items.isEmpty()) return@launch

            val orderNumber = "ORD-${UUID.randomUUID().toString().take(6).uppercase()}"
            val total = _totalAmount.value

            val itemsSummary = items.map { "${it.name} x${it.quantity}" }
            val itemsJson = Json.encodeToString(itemsSummary)

            val order =
                    TRVTOrderEntity(
                            orderNumber = orderNumber,
                            dateMillis = System.currentTimeMillis(),
                            customerName = "Current User",
                            customerPhone = "Stored Phone",
                            totalAmount = total,
                            itemsJson = itemsJson
                    )

            orderDao.insertOrder(order)
            cartDao.clearCart()

            onConfirmed(orderNumber)
        }
    }
}
