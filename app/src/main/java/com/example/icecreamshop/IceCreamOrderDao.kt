package com.example.icecreamshop


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface IceCreamOrderDao {

    @Upsert
    suspend fun insertOrder(iceCreamOrder: IceCreamOrder)

    @Query("SELECT * FROM iceCreamOrders")
    fun getAllOrders(): Flow<List<IceCreamOrder>>

    @Query("SELECT * FROM iceCreamOrders ORDER BY totalCost ASC")
    fun getOrdersSortedByPrice(): Flow<List<IceCreamOrder>>

    @Query("SELECT * FROM iceCreamOrders ORDER BY quantity ASC")
    fun getOrdersSortedByQuantity(): Flow<List<IceCreamOrder>>

    @Delete
    suspend fun deleteOrder(iceCreamOrder: IceCreamOrder)
}