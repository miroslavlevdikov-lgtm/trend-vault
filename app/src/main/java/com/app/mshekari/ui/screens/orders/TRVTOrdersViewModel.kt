package com.app.mshekari.ui.screens.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.mshekari.data.local.dao.OrderDao
import com.app.mshekari.data.local.entity.TRVTOrderEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class TRVTOrdersViewModel(private val orderDao: OrderDao) : ViewModel() {

    private val _orders = MutableStateFlow<List<TRVTOrderEntity>>(emptyList())
    val orders: StateFlow<List<TRVTOrderEntity>> = _orders.asStateFlow()

    init {
        orderDao.getAllOrders().onEach { items -> _orders.value = items }.launchIn(viewModelScope)
    }

    fun deleteOrder(order: TRVTOrderEntity) {
        viewModelScope.launch(viewModelScope.coroutineContext) { orderDao.deleteOrder(order) }
    }
}
