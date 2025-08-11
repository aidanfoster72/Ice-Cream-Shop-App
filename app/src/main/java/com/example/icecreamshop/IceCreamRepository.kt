package com.example.icecreamshop

import kotlinx.coroutines.flow.Flow

class IceCreamRepository(private val dao: IceCreamOrderDao) {

    fun getAllOrders(): Flow<List<IceCreamOrder>> = dao.getAllOrders()

    fun getOrdersSortedByPrice(): Flow<List<IceCreamOrder>> = dao.getOrdersSortedByPrice()

    fun getOrdersSortedByQuantity(): Flow<List<IceCreamOrder>> = dao.getOrdersSortedByQuantity()

    suspend fun insertOrder(iceCreamOrder: IceCreamOrder) {
        dao.insertOrder(iceCreamOrder)
    }

    suspend fun deleteOrder(iceCreamOrder: IceCreamOrder) {
        dao.deleteOrder(iceCreamOrder)
    }
}
