package com.example.icecreamshop

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "iceCreamOrders")
data class IceCreamOrder(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val flavour: String,
    val quantity: Int,
    val totalCost: Double,
    val type: String
)
