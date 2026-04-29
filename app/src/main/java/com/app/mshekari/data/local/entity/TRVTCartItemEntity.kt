package com.app.mshekari.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class TRVTCartItemEntity(
        @PrimaryKey(autoGenerate = true) val id: Int = 0,
        val productId: Int,
        val name: String,
        val description: String,
        val price: Double,
        val imageUrl: String,
        val quantity: Int = 1
)
