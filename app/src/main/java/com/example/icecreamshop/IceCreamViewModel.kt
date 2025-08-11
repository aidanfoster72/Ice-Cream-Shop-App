package com.example.icecreamshop

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow

class IceCreamViewModel(private val repository: IceCreamRepository) : ViewModel() {

    val addedIceCreamItems = mutableStateListOf<IceCreamItemData>()

    fun addItem(item: IceCreamItemData) {
        addedIceCreamItems.add(item)
    }

    fun removeItem(item: IceCreamItemData) {
        addedIceCreamItems.remove(item)
    }

    fun clearItems() {
        addedIceCreamItems.clear()
    }

    fun getAllOrders(): Flow<List<IceCreamOrder>> {
        return repository.getAllOrders()
    }

    fun getOrdersSortedByPrice(): Flow<List<IceCreamOrder>> {
        return repository.getOrdersSortedByPrice()
    }

    fun getOrdersSortedByQuantity(): Flow<List<IceCreamOrder>> {
        return repository.getOrdersSortedByQuantity()
    }

    suspend fun insertOrder(iceCreamOrder: IceCreamOrder) {
        repository.insertOrder(iceCreamOrder)
    }

    suspend fun deleteOrder(iceCreamOrder: IceCreamOrder) {
        repository.deleteOrder(iceCreamOrder)
    }
}
