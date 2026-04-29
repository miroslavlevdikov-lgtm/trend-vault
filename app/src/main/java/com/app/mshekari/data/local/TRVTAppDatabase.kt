package com.app.mshekari.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.app.mshekari.data.local.dao.CartDao
import com.app.mshekari.data.local.dao.OrderDao
import com.app.mshekari.data.local.entity.TRVTCartItemEntity
import com.app.mshekari.data.local.entity.TRVTOrderEntity

@Database(entities = [TRVTCartItemEntity::class, TRVTOrderEntity::class], version = 1, exportSchema = false)
abstract class TRVTAppDatabase : RoomDatabase() {
    abstract fun cartDao(): CartDao
    abstract fun orderDao(): OrderDao
}
