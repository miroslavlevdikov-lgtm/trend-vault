package com.app.mshekari.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class TRVTOrderEntity(
        @PrimaryKey val orderNumber: String,
        val dateMillis: Long,
        val customerName: String,
        val customerPhone: String,
        val totalAmount: Double,
        val itemsJson: String
)
